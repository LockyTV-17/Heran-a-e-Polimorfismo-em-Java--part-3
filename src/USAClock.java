
public non-sealed class USAClock extends Clock {

    private String periodIndicator;

    public void setHour(int hour) {
        SetBeforeMidday();
        if ((hour > 12) && (hour <= 23)) {
            SetAfterMidday();
            this.hour = hour - 12;
        } else if (hour >= 24) {
            this.hour = 0;
        } else {
            this.hour = hour;
        }
    }

    @Override
    public Clock convert(Clock clock) {
        switch (clock) {
            case USAClock usaClock -> {
                this.hour = usaClock.getHour();
                this.periodIndicator = usaClock.getPeriodIndicator();
            }
            case BRLClock brlClock -> this.setHour(brlClock.getHour());
        }
        return this;
    }

    @Override
    public String getTime(){
        return super.getTime()+" " + this.periodIndicator;
    }
    

    public String getPeriodIndicator() {
        return periodIndicator;
    }

    public void SetAfterMidday() {
        this.periodIndicator = "PM";
    }

    public void SetBeforeMidday() {
        this.periodIndicator = "AM";
    }

}
