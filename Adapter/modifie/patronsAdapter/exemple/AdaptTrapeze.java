package patronsAdapter.exemple;

public class AdaptTrapeze implements Icarre {
    Trapeze trap;
    public AdaptTrapeze(Trapeze trap) {
        super();
        this.trap = trap;
    }
    @Override
    public float Aire() {
        return trap.Aire();
    }

    @Override
    public float Périmètre() {
        return trap.périmètre();
    }

}
