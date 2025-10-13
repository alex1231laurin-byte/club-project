import java.util.ArrayList;
import java.util.Iterator;

/**
 * Store details of club memberships.
 * 
 * @author (your name) 
 * @version 7.0
 */
public class Club
{
    // Define any necessary fields here ...
    public ArrayList<Membership> members;
    /**
     * Constructor for objects of class Club
     */
    public Club()
    {
        // Initialise any fields here ...
        this.members = new ArrayList<>();
    }

    /**
     * Add a new member to the club's list of members.
     * @param member The member object to be added.
     */
    public void join(Membership member)
    {
        members.add(member);
    }

    /**
     * @return The number of members (Membership objects) in
     *         the club.
     */
    public int numberOfMembers()
    {
        return members.size();
    }
    
    /**
     * Determine the number of members who joined in the
     * given month.
     * @param month The month we are interested in.
     * @return The number of members who joined in that month.
     */
    public int joinedInMonth(int month){
        int joinedDuringMonth = 0;
        if(month < 1 || month > 12){
            for(Membership member : members){
                if(member.getMonth()==month){
                    joinedDuringMonth++;
                }
            }
        }
        else{
            System.out.println("Invalid number.");
        }
        return joinedDuringMonth;
    }
    
    /**
    * Remove from the club's collection all members who
    * joined in the given month, and return them stored
    * in a separate collection object.
    * @param month The month of the membership.
    * @param year The year of the membership.
    * @return The members who joined in the given month and year.
    */
    public ArrayList<Membership> purge(int month, int year){
        Iterator<Membership> it = members.iterator();
        ArrayList<Membership> purgedMembers = new ArrayList<>();
        if(month > 12 || month < 1){
            System.out.println("Error: month is not correct");
        }
        while(it.hasNext()){
            Membership m = it.next();
            int monthJoined = m.getMonth();
            int yearJoined = m.getYear();
            if(monthJoined == (month) && yearJoined == (year)){
                purgedMembers.add(m);
                it.remove();
            }
        }
        return purgedMembers;
    }
}
