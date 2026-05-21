public class Item {
    private Integer value;
    private Item previous;
    
    public Item(Integer val, Item prev) {
        value = val;
        previous = prev;
    }

    public Integer read(){
        return(value);
    }

    public Item getPrevious(){
        return(previous);
    }
}
