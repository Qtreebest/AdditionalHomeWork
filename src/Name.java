public class Name {
    String name = "Яма";

    public Name(String name) {
        this.name = name;
    }
    String equal = name.toLowerCase();
    public static char[] reverse(String a){
        char[] aA = a.toCharArray();
        char[] temp = new char[aA.length];
        for (int i = 0; i < aA.length; i++) {
            temp[i] = aA[aA.length -1 - i];
        }
        return temp;
    }
    char[] reversd = reverse(name);
    char[] named = name.toCharArray();

    public boolean result(){
        for (int i = 0; i < equal.length(); i++) {
            if (reversd[i] == named[i]){
            }else {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        if (result()){
            return "true";
        }
        return "false";
    }

}
