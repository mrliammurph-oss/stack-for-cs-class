public class Stack {

    private Item top;

    public Stack() {
        top = null;
    }

    //adds an item to the top of the stack
    public void push(Integer value){
        //create a new item at the top with the value that points back to the old top
        top = new Item(value, top);
    }

    //returns null if empty; else return the top value of the stack
    public Integer peek(){
        if(top == null) {
            return(null);
        }

        return(top.read());
    }

    //returns null if empty; else return and remove the top value of the stack
    public Integer pop(){
        if(top == null) {
            return(null);
        }

        Integer value = top.read();
        top = top.getPrevious();
        return(value);
    }
}
