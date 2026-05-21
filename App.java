public class App {
    public static void main(String[] args) throws Exception {
        int pass = 0;
        int fail = 0;

        Stack s = new Stack();

        s.push(3);
        s.push(1);

        Integer v = s.pop();
        if(v==1) pass++;
        else fail++;

        v = s.pop();
        if(v==3) pass++;
        else fail++;

        v = s.pop();
        if(v==null) pass++;
        else fail++;

        s.push(0);
        s.push(-1);
        s.push(Integer.MAX_VALUE);
        
        v = s.peek();
        if(v==Integer.MAX_VALUE) pass++;
        else fail++;

        v = s.pop();
        if(v==Integer.MAX_VALUE) pass++;
        else fail++;

        v = s.pop();
        if(v==-1) pass++;
        else fail++;

        v = s.pop();
        if(v==0) pass++;
        else fail++;

        System.out.println("pass: " + pass + " fail: " + fail);
    }
}
