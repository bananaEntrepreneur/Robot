package Model.units;

import Model.gamefield.Cell;
import Model.ownership.CanOwnUnit;
import Model.ownership.Unit;

// Фрагмент стены
public class Wall extends Unit {

    @Override
    protected boolean canBelongTo(CanOwnUnit owner) {
        return owner instanceof Cell;
    }

    @Override
    public String toString() {
        return "W";
    }
}
