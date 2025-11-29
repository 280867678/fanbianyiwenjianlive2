package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

public class StateSet {
    private static final boolean DEBUG = false;
    public static final String TAG = "ConstraintLayoutStates";
    private SparseArray<ConstraintSet> mConstraintSetMap = new SparseArray();
    private ConstraintsChangedListener mConstraintsChangedListener = null;
    int mCurrentConstraintNumber = -1;
    int mCurrentStateId = -1;
    ConstraintSet mDefaultConstraintSet;
    int mDefaultState = -1;
    private SparseArray<State> mStateList = new SparseArray();

    static class State {
        int mConstraintID = -1;
        int mId;
        boolean mIsLayout;
        ArrayList<Variant> mVariants = new ArrayList();

        public State(Context context, XmlPullParser xmlPullParser) {
            int i = 0;
            this.mIsLayout = false;
            xmlPullParser = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.State);
            int indexCount = xmlPullParser.getIndexCount();
            while (i < indexCount) {
                int index = xmlPullParser.getIndex(i);
                if (index == R.styleable.State_android_id) {
                    this.mId = xmlPullParser.getResourceId(index, this.mId);
                } else if (index == R.styleable.State_constraints) {
                    this.mConstraintID = xmlPullParser.getResourceId(index, this.mConstraintID);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.mConstraintID);
                    context.getResources().getResourceName(this.mConstraintID);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        this.mIsLayout = true;
                    }
                }
                i++;
            }
            xmlPullParser.recycle();
        }

        void add(Variant variant) {
            this.mVariants.add(variant);
        }

        public int findMatch(float f, float f2) {
            for (int i = 0; i < this.mVariants.size(); i++) {
                if (((Variant) this.mVariants.get(i)).match(f, f2)) {
                    return i;
                }
            }
            return -1;
        }
    }

    static class Variant {
        int mConstraintID = -1;
        int mId;
        boolean mIsLayout;
        float mMaxHeight = Float.NaN;
        float mMaxWidth = Float.NaN;
        float mMinHeight = Float.NaN;
        float mMinWidth = Float.NaN;

        public Variant(Context context, XmlPullParser xmlPullParser) {
            int i = 0;
            this.mIsLayout = false;
            xmlPullParser = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.Variant);
            int indexCount = xmlPullParser.getIndexCount();
            while (i < indexCount) {
                int index = xmlPullParser.getIndex(i);
                if (index == R.styleable.Variant_constraints) {
                    this.mConstraintID = xmlPullParser.getResourceId(index, this.mConstraintID);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.mConstraintID);
                    context.getResources().getResourceName(this.mConstraintID);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        this.mIsLayout = true;
                    }
                } else if (index == R.styleable.Variant_region_heightLessThan) {
                    this.mMaxHeight = xmlPullParser.getDimension(index, this.mMaxHeight);
                } else if (index == R.styleable.Variant_region_heightMoreThan) {
                    this.mMinHeight = xmlPullParser.getDimension(index, this.mMinHeight);
                } else if (index == R.styleable.Variant_region_widthLessThan) {
                    this.mMaxWidth = xmlPullParser.getDimension(index, this.mMaxWidth);
                } else if (index == R.styleable.Variant_region_widthMoreThan) {
                    this.mMinWidth = xmlPullParser.getDimension(index, this.mMinWidth);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
                i++;
            }
            xmlPullParser.recycle();
        }

        boolean match(float f, float f2) {
            if (!Float.isNaN(this.mMinWidth) && f < this.mMinWidth) {
                return false;
            }
            if (!Float.isNaN(this.mMinHeight) && f2 < this.mMinHeight) {
                return false;
            }
            if (!Float.isNaN(this.mMaxWidth) && f > this.mMaxWidth) {
                return false;
            }
            if (Float.isNaN(this.mMaxHeight) != null || f2 <= this.mMaxHeight) {
                return true;
            }
            return false;
        }
    }

    public StateSet(Context context, XmlPullParser xmlPullParser) {
        load(context, xmlPullParser);
    }

    private void load(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.StateSet);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == R.styleable.StateSet_defaultState) {
                this.mDefaultState = obtainStyledAttributes.getResourceId(index, this.mDefaultState);
            }
        }
        State state = null;
        try {
            indexCount = xmlPullParser.getEventType();
            while (indexCount != 1) {
                if (indexCount != 0) {
                    String str = "StateSet";
                    if (indexCount == 2) {
                        String name = xmlPullParser.getName();
                        Object obj = -1;
                        switch (name.hashCode()) {
                            case 80204913:
                                if (name.equals("State")) {
                                    obj = 2;
                                    break;
                                }
                                break;
                            case 1301459538:
                                if (name.equals("LayoutDescription")) {
                                    obj = null;
                                    break;
                                }
                                break;
                            case 1382829617:
                                if (name.equals(str)) {
                                    obj = 1;
                                    break;
                                }
                                break;
                            case 1901439077:
                                if (name.equals("Variant")) {
                                    obj = 3;
                                    break;
                                }
                                break;
                            default:
                                break;
                        }
                        if (!(obj == null || obj == 1)) {
                            if (obj == 2) {
                                state = new State(context, xmlPullParser);
                                this.mStateList.put(state.mId, state);
                            } else if (obj != 3) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("unknown tag ");
                                stringBuilder.append(name);
                                Log.v("ConstraintLayoutStates", stringBuilder.toString());
                            } else {
                                Variant variant = new Variant(context, xmlPullParser);
                                if (state != null) {
                                    state.add(variant);
                                }
                            }
                        }
                    } else if (indexCount == 3) {
                        if (str.equals(xmlPullParser.getName())) {
                            return;
                        }
                    }
                } else {
                    xmlPullParser.getName();
                }
                indexCount = xmlPullParser.next();
            }
        } catch (Context context2) {
            context2.printStackTrace();
        } catch (Context context22) {
            context22.printStackTrace();
        }
    }

    public boolean needsToChange(int i, float f, float f2) {
        int i2 = this.mCurrentStateId;
        if (i2 != i) {
            return true;
        }
        State state = (State) (i == -1 ? this.mStateList.valueAt(0) : this.mStateList.get(i2));
        i2 = this.mCurrentConstraintNumber;
        return (i2 == -1 || !((Variant) state.mVariants.get(i2)).match(f, f2)) && this.mCurrentConstraintNumber != state.findMatch(f, f2);
    }

    public void setOnConstraintsChanged(ConstraintsChangedListener constraintsChangedListener) {
        this.mConstraintsChangedListener = constraintsChangedListener;
    }

    public int stateGetConstraintID(int i, int i2, int i3) {
        return updateConstraints(-1, i, (float) i2, (float) i3);
    }

    public int convertToConstraintSet(int i, int i2, float f, float f2) {
        State state = (State) this.mStateList.get(i2);
        if (state == null) {
            return i2;
        }
        if (f != -1.0f) {
            if (f2 != -1.0f) {
                i2 = 0;
                Iterator it = state.mVariants.iterator();
                while (it.hasNext()) {
                    Variant variant = (Variant) it.next();
                    if (variant.match(f, f2)) {
                        if (i == variant.mConstraintID) {
                            return i;
                        }
                        i2 = variant;
                    }
                }
                if (i2 != 0) {
                    return i2.mConstraintID;
                }
                return state.mConstraintID;
            }
        }
        if (state.mConstraintID == i) {
            return i;
        }
        i2 = state.mVariants.iterator();
        while (i2.hasNext() != null) {
            if (i == ((Variant) i2.next()).mConstraintID) {
                return i;
            }
        }
        return state.mConstraintID;
    }

    public int updateConstraints(int i, int i2, float f, float f2) {
        if (i == i2) {
            if (i2 == -1) {
                i2 = (State) this.mStateList.valueAt(0);
            } else {
                i2 = (State) this.mStateList.get(this.mCurrentStateId);
            }
            if (i2 == 0) {
                return -1;
            }
            if (this.mCurrentConstraintNumber != -1 && ((Variant) i2.mVariants.get(i)).match(f, f2)) {
                return i;
            }
            int findMatch = i2.findMatch(f, f2);
            if (i == findMatch) {
                return i;
            }
            return findMatch == -1 ? i2.mConstraintID : ((Variant) i2.mVariants.get(findMatch)).mConstraintID;
        }
        State state = (State) this.mStateList.get(i2);
        if (state == null) {
            return -1;
        }
        i2 = state.findMatch(f, f2);
        return i2 == -1 ? state.mConstraintID : ((Variant) state.mVariants.get(i2)).mConstraintID;
    }
}
