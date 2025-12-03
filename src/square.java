public class square extends shape {
 private int sidelength;

    public int getSidelength() {
        return sidelength;
    }

    public void setSidelength(int sidelength) {
        this.sidelength = sidelength;
    }
    public int calculatedArea (){
        return sidelength * sidelength;

    }


}
