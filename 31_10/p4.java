import java.util.InputMismatchException;
import java.util.Scanner;


class OutsidePossible extends Exception{
    public OutsidePossible(String m){
        super(m);
    }
}

class SeatAlreadyBookedException extends Exception{
    public SeatAlreadyBookedException(String m){
        super(m);
    }
}

class Reservation{

    static int[] seats = new int[10];
    static int c = 0;

    int seat;

    void input(){

        Scanner scan = new Scanner(System.in);
        boolean val = true, booked = false;

        while(val){
            try{
                if(c >= seats.length){
                    System.out.println("Seats are full");
                    break;
                }

                System.out.print("Seat Number(1-10) : ");
                seat = scan.nextInt();

                if(seat > 10 || seat < 1)
                    throw new OutsidePossible("Invalid seat number");

                for(int i = 1; i < c; i++){
                    if(seats[i]==seat)
                        throw new SeatAlreadyBookedException("Seat is already booked");
                }

                seats[c] = seat;
                c++;
                booked = true;
                val = false;

            }

            catch(InputMismatchException e){
                System.out.println("Not a number, try again");
                scan.next();
            }

            catch(OutsidePossible e){
                System.out.println(e.getMessage());
            }

            catch(SeatAlreadyBookedException e){
                System.out.println(e.getMessage());
            }

            finally{
                if(booked)
                    System.out.println("Transaction Complete");
                else
                    System.out.println("Transaction Failed, Retry");
            }
        }

        scan.close();
    }
}

public class p4{
    public static void main(String args[]){
        Reservation r1 = new Reservation();
        r1.input();
    }
}