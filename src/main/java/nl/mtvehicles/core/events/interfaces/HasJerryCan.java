package nl.mtvehicles.core.events.interfaces;

/**
 * Interface for all events with jerrycans
 */
public interface HasJerryCan {

    /**
     * Get current fuel in the jerry can (before the event is executed), rounded down to whole litres
     * @return Current fuel in the jerry can
     * @see #getExactJerryCanFuel()
     */
    public int getJerryCanFuel();

    /**
     * Get current fuel in the jerry can (before the event is executed), including fractions of a litre
     * @return Current fuel in the jerry can
     */
    public default double getExactJerryCanFuel() {
        return getJerryCanFuel();
    }

    /**
     * Get the size of the jerry can (in litres)
     * @return Size of the jerry can
     */
    public int getJerryCanSize();

}
