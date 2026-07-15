package pt.ipbeja.estig.po2.snowman.model;

import java.util.List;

public class SnowBall extends MobileElement{

    private SnowBallType snowBallType;

    public SnowBall(int row, int col, SnowBallType snowBallType) {
        super(row, col);
        this.snowBallType = snowBallType;
    }

    public void grow() {
        if(this.snowBallType == SnowBallType.SMALL) {
            this.snowBallType = SnowBallType.AVERAGE;
        } else if(this.snowBallType == SnowBallType.AVERAGE) {
            this.snowBallType = SnowBallType.BIG;
        }
    }

    public boolean isComposite() {
        return this.snowBallType == SnowBallType.BIG_SMALL || this.snowBallType == SnowBallType.AVERAGE_SMALL ||
                this.snowBallType == SnowBallType.BIG_AVERAGE;
    }

    public SnowBallType getSnowBallType() {
        return snowBallType;
    }

    public SnowBall clone() {
        return new SnowBall(getRow(), getCol(), snowBallType);
    }
}