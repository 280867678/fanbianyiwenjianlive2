package androidx.constraintlayout.widget;

import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout.LayoutParams;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

public class ConstraintProperties {
    public static final int BASELINE = 5;
    public static final int BOTTOM = 4;
    public static final int END = 7;
    public static final int LEFT = 1;
    public static final int MATCH_CONSTRAINT = 0;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    public static final int PARENT_ID = 0;
    public static final int RIGHT = 2;
    public static final int START = 6;
    public static final int TOP = 3;
    public static final int UNSET = -1;
    public static final int WRAP_CONTENT = -2;
    LayoutParams mParams;
    View mView;

    private String sideToString(int i) {
        switch (i) {
            case 1:
                return TtmlNode.LEFT;
            case 2:
                return TtmlNode.RIGHT;
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return TtmlNode.START;
            case 7:
                return TtmlNode.END;
            default:
                return "undefined";
        }
    }

    public void apply() {
    }

    public ConstraintProperties scaleY(float f) {
        return this;
    }

    public ConstraintProperties center(int i, int i2, int i3, int i4, int i5, int i6, float f) {
        String str = "margin must be > 0";
        if (i3 < 0) {
            throw new IllegalArgumentException(str);
        } else if (i6 < 0) {
            throw new IllegalArgumentException(str);
        } else if (f <= 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 6) {
                        if (i2 != 7) {
                            connect(3, i, i2, i3);
                            connect(4, i4, i5, i6);
                            this.mParams.verticalBias = f;
                            return this;
                        }
                    }
                    connect(6, i, i2, i3);
                    connect(7, i4, i5, i6);
                    this.mParams.horizontalBias = f;
                    return this;
                }
            }
            connect(1, i, i2, i3);
            connect(2, i4, i5, i6);
            this.mParams.horizontalBias = f;
            return this;
        }
    }

    public ConstraintProperties centerHorizontally(int i, int i2, int i3, int i4, int i5, int i6, float f) {
        connect(1, i, i2, i3);
        connect(2, i4, i5, i6);
        this.mParams.horizontalBias = f;
        return this;
    }

    public ConstraintProperties centerHorizontallyRtl(int i, int i2, int i3, int i4, int i5, int i6, float f) {
        connect(6, i, i2, i3);
        connect(7, i4, i5, i6);
        this.mParams.horizontalBias = f;
        return this;
    }

    public ConstraintProperties centerVertically(int i, int i2, int i3, int i4, int i5, int i6, float f) {
        connect(3, i, i2, i3);
        connect(4, i4, i5, i6);
        this.mParams.verticalBias = f;
        return this;
    }

    public ConstraintProperties centerHorizontally(int i) {
        if (i == 0) {
            center(0, 1, 0, 0, 2, 0, 0.5f);
        } else {
            center(i, 2, 0, i, 1, 0, 0.5f);
        }
        return this;
    }

    public ConstraintProperties centerHorizontallyRtl(int i) {
        if (i == 0) {
            center(0, 6, 0, 0, 7, 0, 0.5f);
        } else {
            center(i, 7, 0, i, 6, 0, 0.5f);
        }
        return this;
    }

    public ConstraintProperties centerVertically(int i) {
        if (i == 0) {
            center(0, 3, 0, 0, 4, 0, 0.5f);
        } else {
            center(i, 4, 0, i, 3, 0, 0.5f);
        }
        return this;
    }

    public ConstraintProperties removeConstraints(int i) {
        switch (i) {
            case 1:
                i = this.mParams;
                i.leftToRight = -1;
                i.leftToLeft = -1;
                i.leftMargin = -1;
                i.goneLeftMargin = -1;
                break;
            case 2:
                i = this.mParams;
                i.rightToRight = -1;
                i.rightToLeft = -1;
                i.rightMargin = -1;
                i.goneRightMargin = -1;
                break;
            case 3:
                i = this.mParams;
                i.topToBottom = -1;
                i.topToTop = -1;
                i.topMargin = -1;
                i.goneTopMargin = -1;
                break;
            case 4:
                i = this.mParams;
                i.bottomToTop = -1;
                i.bottomToBottom = -1;
                i.bottomMargin = -1;
                i.goneBottomMargin = -1;
                break;
            case 5:
                this.mParams.baselineToBaseline = -1;
                break;
            case 6:
                i = this.mParams;
                i.startToEnd = -1;
                i.startToStart = -1;
                i.setMarginStart(-1);
                this.mParams.goneStartMargin = -1;
                break;
            case 7:
                i = this.mParams;
                i.endToStart = -1;
                i.endToEnd = -1;
                i.setMarginEnd(-1);
                this.mParams.goneEndMargin = -1;
                break;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
        return this;
    }

    public ConstraintProperties margin(int i, int i2) {
        switch (i) {
            case 1:
                this.mParams.leftMargin = i2;
                break;
            case 2:
                this.mParams.rightMargin = i2;
                break;
            case 3:
                this.mParams.topMargin = i2;
                break;
            case 4:
                this.mParams.bottomMargin = i2;
                break;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                this.mParams.setMarginStart(i2);
                break;
            case 7:
                this.mParams.setMarginEnd(i2);
                break;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
        return this;
    }

    public ConstraintProperties goneMargin(int i, int i2) {
        switch (i) {
            case 1:
                this.mParams.goneLeftMargin = i2;
                break;
            case 2:
                this.mParams.goneRightMargin = i2;
                break;
            case 3:
                this.mParams.goneTopMargin = i2;
                break;
            case 4:
                this.mParams.goneBottomMargin = i2;
                break;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                this.mParams.goneStartMargin = i2;
                break;
            case 7:
                this.mParams.goneEndMargin = i2;
                break;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
        return this;
    }

    public ConstraintProperties horizontalBias(float f) {
        this.mParams.horizontalBias = f;
        return this;
    }

    public ConstraintProperties verticalBias(float f) {
        this.mParams.verticalBias = f;
        return this;
    }

    public ConstraintProperties dimensionRatio(String str) {
        this.mParams.dimensionRatio = str;
        return this;
    }

    public ConstraintProperties visibility(int i) {
        this.mView.setVisibility(i);
        return this;
    }

    public ConstraintProperties alpha(float f) {
        this.mView.setAlpha(f);
        return this;
    }

    public ConstraintProperties elevation(float f) {
        if (VERSION.SDK_INT >= 21) {
            this.mView.setElevation(f);
        }
        return this;
    }

    public ConstraintProperties rotation(float f) {
        this.mView.setRotation(f);
        return this;
    }

    public ConstraintProperties rotationX(float f) {
        this.mView.setRotationX(f);
        return this;
    }

    public ConstraintProperties rotationY(float f) {
        this.mView.setRotationY(f);
        return this;
    }

    public ConstraintProperties scaleX(float f) {
        this.mView.setScaleY(f);
        return this;
    }

    public ConstraintProperties transformPivotX(float f) {
        this.mView.setPivotX(f);
        return this;
    }

    public ConstraintProperties transformPivotY(float f) {
        this.mView.setPivotY(f);
        return this;
    }

    public ConstraintProperties transformPivot(float f, float f2) {
        this.mView.setPivotX(f);
        this.mView.setPivotY(f2);
        return this;
    }

    public ConstraintProperties translationX(float f) {
        this.mView.setTranslationX(f);
        return this;
    }

    public ConstraintProperties translationY(float f) {
        this.mView.setTranslationY(f);
        return this;
    }

    public ConstraintProperties translation(float f, float f2) {
        this.mView.setTranslationX(f);
        this.mView.setTranslationY(f2);
        return this;
    }

    public ConstraintProperties translationZ(float f) {
        if (VERSION.SDK_INT >= 21) {
            this.mView.setTranslationZ(f);
        }
        return this;
    }

    public ConstraintProperties constrainHeight(int i) {
        this.mParams.height = i;
        return this;
    }

    public ConstraintProperties constrainWidth(int i) {
        this.mParams.width = i;
        return this;
    }

    public ConstraintProperties constrainMaxHeight(int i) {
        this.mParams.matchConstraintMaxHeight = i;
        return this;
    }

    public ConstraintProperties constrainMaxWidth(int i) {
        this.mParams.matchConstraintMaxWidth = i;
        return this;
    }

    public ConstraintProperties constrainMinHeight(int i) {
        this.mParams.matchConstraintMinHeight = i;
        return this;
    }

    public ConstraintProperties constrainMinWidth(int i) {
        this.mParams.matchConstraintMinWidth = i;
        return this;
    }

    public ConstraintProperties constrainDefaultHeight(int i) {
        this.mParams.matchConstraintDefaultHeight = i;
        return this;
    }

    public ConstraintProperties constrainDefaultWidth(int i) {
        this.mParams.matchConstraintDefaultWidth = i;
        return this;
    }

    public ConstraintProperties horizontalWeight(float f) {
        this.mParams.horizontalWeight = f;
        return this;
    }

    public ConstraintProperties verticalWeight(float f) {
        this.mParams.verticalWeight = f;
        return this;
    }

    public ConstraintProperties horizontalChainStyle(int i) {
        this.mParams.horizontalChainStyle = i;
        return this;
    }

    public ConstraintProperties verticalChainStyle(int i) {
        this.mParams.verticalChainStyle = i;
        return this;
    }

    public ConstraintProperties addToHorizontalChain(int i, int i2) {
        connect(1, i, i == 0 ? 1 : 2, 0);
        connect(2, i2, i2 == 0 ? 2 : 1, 0);
        if (i != 0) {
            new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(i)).connect(2, this.mView.getId(), 1, 0);
        }
        if (i2 != 0) {
            new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(i2)).connect(1, this.mView.getId(), 2, 0);
        }
        return this;
    }

    public ConstraintProperties addToHorizontalChainRTL(int i, int i2) {
        connect(6, i, i == 0 ? 6 : 7, 0);
        connect(7, i2, i2 == 0 ? 7 : 6, 0);
        if (i != 0) {
            new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(i)).connect(7, this.mView.getId(), 6, 0);
        }
        if (i2 != 0) {
            new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(i2)).connect(6, this.mView.getId(), 7, 0);
        }
        return this;
    }

    public ConstraintProperties addToVerticalChain(int i, int i2) {
        connect(3, i, i == 0 ? 3 : 4, 0);
        connect(4, i2, i2 == 0 ? 4 : 3, 0);
        if (i != 0) {
            new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(i)).connect(4, this.mView.getId(), 3, 0);
        }
        if (i2 != 0) {
            new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(i2)).connect(3, this.mView.getId(), 4, 0);
        }
        return this;
    }

    public ConstraintProperties removeFromVerticalChain() {
        LayoutParams layoutParams = this.mParams;
        int i = layoutParams.topToBottom;
        int i2 = layoutParams.bottomToTop;
        if (!(i == -1 && i2 == -1)) {
            ConstraintProperties constraintProperties = new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(i));
            ConstraintProperties constraintProperties2 = new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(i2));
            if (i != -1 && i2 != -1) {
                constraintProperties.connect(4, i2, 3, 0);
                constraintProperties2.connect(3, i, 4, 0);
            } else if (!(i == -1 && i2 == -1)) {
                layoutParams = this.mParams;
                i = layoutParams.bottomToBottom;
                if (i != -1) {
                    constraintProperties.connect(4, i, 4, 0);
                } else {
                    i2 = layoutParams.topToTop;
                    if (i2 != -1) {
                        constraintProperties2.connect(3, i2, 3, 0);
                    }
                }
            }
        }
        removeConstraints(3);
        removeConstraints(4);
        return this;
    }

    public ConstraintProperties removeFromHorizontalChain() {
        LayoutParams layoutParams = this.mParams;
        int i = layoutParams.leftToRight;
        int i2 = layoutParams.rightToLeft;
        if (i == -1) {
            if (i2 == -1) {
                i2 = layoutParams.startToEnd;
                int i3 = layoutParams.endToStart;
                if (!(i2 == -1 && i3 == -1)) {
                    ConstraintProperties constraintProperties = new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(i2));
                    ConstraintProperties constraintProperties2 = new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(i3));
                    if (i2 != -1 && i3 != -1) {
                        constraintProperties.connect(7, i3, 6, 0);
                        constraintProperties2.connect(6, i, 7, 0);
                    } else if (!(i == -1 && i3 == -1)) {
                        layoutParams = this.mParams;
                        i = layoutParams.rightToRight;
                        if (i != -1) {
                            constraintProperties.connect(7, i, 7, 0);
                        } else {
                            i3 = layoutParams.leftToLeft;
                            if (i3 != -1) {
                                constraintProperties2.connect(6, i3, 6, 0);
                            }
                        }
                    }
                }
                removeConstraints(6);
                removeConstraints(7);
                return this;
            }
        }
        ConstraintProperties constraintProperties3 = new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(i));
        ConstraintProperties constraintProperties4 = new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(i2));
        if (i != -1 && i2 != -1) {
            constraintProperties3.connect(2, i2, 1, 0);
            constraintProperties4.connect(1, i, 2, 0);
        } else if (!(i == -1 && i2 == -1)) {
            LayoutParams layoutParams2 = this.mParams;
            i2 = layoutParams2.rightToRight;
            if (i2 != -1) {
                constraintProperties3.connect(2, i2, 2, 0);
            } else {
                i = layoutParams2.leftToLeft;
                if (i != -1) {
                    constraintProperties4.connect(1, i, 1, 0);
                }
            }
        }
        removeConstraints(1);
        removeConstraints(2);
        return this;
    }

    public ConstraintProperties connect(int i, int i2, int i3, int i4) {
        String str = "right to ";
        String str2 = " undefined";
        switch (i) {
            case 1:
                if (i3 == 1) {
                    i = this.mParams;
                    i.leftToLeft = i2;
                    i.leftToRight = -1;
                } else if (i3 == 2) {
                    i = this.mParams;
                    i.leftToRight = i2;
                    i.leftToLeft = -1;
                } else {
                    i2 = new StringBuilder();
                    i2.append("Left to ");
                    i2.append(sideToString(i3));
                    i2.append(str2);
                    throw new IllegalArgumentException(i2.toString());
                }
                this.mParams.leftMargin = i4;
                break;
            case 2:
                if (i3 == 1) {
                    i = this.mParams;
                    i.rightToLeft = i2;
                    i.rightToRight = -1;
                } else if (i3 == 2) {
                    i = this.mParams;
                    i.rightToRight = i2;
                    i.rightToLeft = -1;
                } else {
                    i2 = new StringBuilder();
                    i2.append(str);
                    i2.append(sideToString(i3));
                    i2.append(str2);
                    throw new IllegalArgumentException(i2.toString());
                }
                this.mParams.rightMargin = i4;
                break;
            case 3:
                if (i3 == 3) {
                    i = this.mParams;
                    i.topToTop = i2;
                    i.topToBottom = -1;
                    i.baselineToBaseline = -1;
                } else if (i3 == 4) {
                    i = this.mParams;
                    i.topToBottom = i2;
                    i.topToTop = -1;
                    i.baselineToBaseline = -1;
                } else {
                    i2 = new StringBuilder();
                    i2.append(str);
                    i2.append(sideToString(i3));
                    i2.append(str2);
                    throw new IllegalArgumentException(i2.toString());
                }
                this.mParams.topMargin = i4;
                break;
            case 4:
                if (i3 == 4) {
                    i = this.mParams;
                    i.bottomToBottom = i2;
                    i.bottomToTop = -1;
                    i.baselineToBaseline = -1;
                } else if (i3 == 3) {
                    i = this.mParams;
                    i.bottomToTop = i2;
                    i.bottomToBottom = -1;
                    i.baselineToBaseline = -1;
                } else {
                    i2 = new StringBuilder();
                    i2.append(str);
                    i2.append(sideToString(i3));
                    i2.append(str2);
                    throw new IllegalArgumentException(i2.toString());
                }
                this.mParams.bottomMargin = i4;
                break;
            case 5:
                if (i3 == 5) {
                    i = this.mParams;
                    i.baselineToBaseline = i2;
                    i.bottomToBottom = -1;
                    i.bottomToTop = -1;
                    i.topToTop = -1;
                    i.topToBottom = -1;
                    break;
                }
                i2 = new StringBuilder();
                i2.append(str);
                i2.append(sideToString(i3));
                i2.append(str2);
                throw new IllegalArgumentException(i2.toString());
            case 6:
                if (i3 == 6) {
                    i = this.mParams;
                    i.startToStart = i2;
                    i.startToEnd = -1;
                } else if (i3 == 7) {
                    i = this.mParams;
                    i.startToEnd = i2;
                    i.startToStart = -1;
                } else {
                    i2 = new StringBuilder();
                    i2.append(str);
                    i2.append(sideToString(i3));
                    i2.append(str2);
                    throw new IllegalArgumentException(i2.toString());
                }
                if (VERSION.SDK_INT >= 17) {
                    this.mParams.setMarginStart(i4);
                    break;
                }
                break;
            case 7:
                if (i3 == 7) {
                    i = this.mParams;
                    i.endToEnd = i2;
                    i.endToStart = -1;
                } else if (i3 == 6) {
                    i = this.mParams;
                    i.endToStart = i2;
                    i.endToEnd = -1;
                } else {
                    i2 = new StringBuilder();
                    i2.append(str);
                    i2.append(sideToString(i3));
                    i2.append(str2);
                    throw new IllegalArgumentException(i2.toString());
                }
                if (VERSION.SDK_INT >= 17) {
                    this.mParams.setMarginEnd(i4);
                    break;
                }
                break;
            default:
                i4 = new StringBuilder();
                i4.append(sideToString(i));
                i4.append(" to ");
                i4.append(sideToString(i3));
                i4.append(" unknown");
                throw new IllegalArgumentException(i4.toString());
        }
        return this;
    }

    public ConstraintProperties(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof LayoutParams) {
            this.mParams = (LayoutParams) layoutParams;
            this.mView = view;
            return;
        }
        throw new RuntimeException("Only children of ConstraintLayout.LayoutParams supported");
    }
}
