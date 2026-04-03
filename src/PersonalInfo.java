public class PersonalInfo {
    private String name;
    private double id;

    public PersonalInfo(String name){
        this.name = name;
        this.id = 0;
    }
    public double alloteId(){
        double alloteId = Math.random() * 1000 + 500;
        return this.id = alloteId;
    }
    public void name(){
        String fullName = this.name;
        String[] pieces = fullName.split(" ");
        for (int i = 0; i < pieces.length; i++) {
            System.out.println(pieces[i]);
        }
    }
    @Override
    public String toString() {
        return this.name + " id: " + this.alloteId();
    }
}
