class bank {
    String name;
    int accno;
    double bal;
    
    void setName(String arg){
        name=arg;
    }
    void setAccno(int arg){
        accno=arg;
    }
    void setBal(int arg){
        bal=arg;
    }
     
    String getName(){
        return name;
    }
     int getAccno(){
        return accno;
    }
     double getBal(){
        return bal;
    }
}