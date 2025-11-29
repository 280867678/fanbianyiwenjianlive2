package androidx.constraintlayout.widget;

import android.content.Context;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

public class ConstraintLayoutStates {
    private static final boolean DEBUG = false;
    public static final String TAG = "ConstraintLayoutStates";
    private final ConstraintLayout mConstraintLayout;
    private SparseArray<ConstraintSet> mConstraintSetMap = new SparseArray();
    private ConstraintsChangedListener mConstraintsChangedListener = null;
    int mCurrentConstraintNumber = -1;
    int mCurrentStateId = -1;
    ConstraintSet mDefaultConstraintSet;
    private SparseArray<State> mStateList = new SparseArray();

    static class State {
        int mConstraintID = -1;
        ConstraintSet mConstraintSet;
        int mId;
        ArrayList<Variant> mVariants = new ArrayList();

        public State(Context context, XmlPullParser xmlPullParser) {
            xmlPullParser = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.State);
            int indexCount = xmlPullParser.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = xmlPullParser.getIndex(i);
                if (index == R.styleable.State_android_id) {
                    this.mId = xmlPullParser.getResourceId(index, this.mId);
                } else if (index == R.styleable.State_constraints) {
                    this.mConstraintID = xmlPullParser.getResourceId(index, this.mConstraintID);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.mConstraintID);
                    context.getResources().getResourceName(this.mConstraintID);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        this.mConstraintSet = new ConstraintSet();
                        this.mConstraintSet.clone(context, this.mConstraintID);
                    }
                }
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
        ConstraintSet mConstraintSet;
        int mId;
        float mMaxHeight = Float.NaN;
        float mMaxWidth = Float.NaN;
        float mMinHeight = Float.NaN;
        float mMinWidth = Float.NaN;

        public Variant(Context context, XmlPullParser xmlPullParser) {
            xmlPullParser = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.Variant);
            int indexCount = xmlPullParser.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = xmlPullParser.getIndex(i);
                if (index == R.styleable.Variant_constraints) {
                    this.mConstraintID = xmlPullParser.getResourceId(index, this.mConstraintID);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.mConstraintID);
                    context.getResources().getResourceName(this.mConstraintID);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        this.mConstraintSet = new ConstraintSet();
                        this.mConstraintSet.clone(context, this.mConstraintID);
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

    ConstraintLayoutStates(Context context, ConstraintLayout constraintLayout, int i) {
        this.mConstraintLayout = constraintLayout;
        load(context, i);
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

    public void updateConstraints(int i, float f, float f2) {
        int i2 = this.mCurrentStateId;
        if (i2 == i) {
            if (i == -1) {
                i = (State) this.mStateList.valueAt(0);
            } else {
                i = (State) this.mStateList.get(i2);
            }
            i2 = this.mCurrentConstraintNumber;
            if (i2 == -1 || !((Variant) i.mVariants.get(i2)).match(f, f2)) {
                f = i.findMatch(f, f2);
                if (this.mCurrentConstraintNumber != f) {
                    if (f == Float.NaN) {
                        f2 = this.mDefaultConstraintSet;
                    } else {
                        f2 = ((Variant) i.mVariants.get(f)).mConstraintSet;
                    }
                    if (f == Float.NaN) {
                        i = i.mConstraintID;
                    } else {
                        i = ((Variant) i.mVariants.get(f)).mConstraintID;
                    }
                    if (f2 != null) {
                        this.mCurrentConstraintNumber = f;
                        f = this.mConstraintsChangedListener;
                        if (f != null) {
                            f.preLayoutChange(-1, i);
                        }
                        f2.applyTo(this.mConstraintLayout);
                        f = this.mConstraintsChangedListener;
                        if (f != null) {
                            f.postLayoutChange(-1, i);
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            return;
        }
        ConstraintSet constraintSet;
        this.mCurrentStateId = i;
        State state = (State) this.mStateList.get(this.mCurrentStateId);
        int findMatch = state.findMatch(f, f2);
        if (findMatch == -1) {
            constraintSet = state.mConstraintSet;
        } else {
            constraintSet = ((Variant) state.mVariants.get(findMatch)).mConstraintSet;
        }
        if (findMatch == -1) {
            i2 = state.mConstraintID;
        } else {
            i2 = ((Variant) state.mVariants.get(findMatch)).mConstraintID;
        }
        if (constraintSet == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("NO Constraint set found ! id=");
            stringBuilder.append(i);
            stringBuilder.append(", dim =");
            stringBuilder.append(f);
            stringBuilder.append(", ");
            stringBuilder.append(f2);
            Log.v("ConstraintLayoutStates", stringBuilder.toString());
            return;
        }
        this.mCurrentConstraintNumber = findMatch;
        f = this.mConstraintsChangedListener;
        if (f != null) {
            f.preLayoutChange(i, i2);
        }
        constraintSet.applyTo(this.mConstraintLayout);
        f = this.mConstraintsChangedListener;
        if (f != null) {
            f.postLayoutChange(i, i2);
        }
    }

    public void setOnConstraintsChanged(ConstraintsChangedListener constraintsChangedListener) {
        this.mConstraintsChangedListener = constraintsChangedListener;
    }

    private void load(Context context, int i) {
        i = context.getResources().getXml(i);
        State state = null;
        try {
            for (int eventType = i.getEventType(); eventType != 1; eventType = i.next()) {
                if (eventType == 0) {
                    i.getName();
                } else if (eventType == 2) {
                    String name = i.getName();
                    int i2 = -1;
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                i2 = 4;
                                break;
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                i2 = 2;
                                break;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                i2 = 1;
                                break;
                            }
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                i2 = 0;
                                break;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                i2 = 3;
                                break;
                            }
                            break;
                        default:
                            break;
                    }
                    if (!(i2 == 0 || i2 == 1)) {
                        if (i2 == 2) {
                            state = new State(context, i);
                            this.mStateList.put(state.mId, state);
                        } else if (i2 == 3) {
                            Variant variant = new Variant(context, i);
                            if (state != null) {
                                state.add(variant);
                            }
                        } else if (i2 != 4) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("unknown tag ");
                            stringBuilder.append(name);
                            Log.v("ConstraintLayoutStates", stringBuilder.toString());
                        } else {
                            parseConstraintSet(context, i);
                        }
                    }
                }
            }
        } catch (Context context2) {
            context2.printStackTrace();
        } catch (Context context22) {
            context22.printStackTrace();
        }
    }

    private void parseConstraintSet(Context context, XmlPullParser xmlPullParser) {
        ConstraintSet constraintSet = new ConstraintSet();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String str = "id";
            if (str.equals(xmlPullParser.getAttributeName(i))) {
                String attributeValue = xmlPullParser.getAttributeValue(i);
                if (attributeValue.contains("/")) {
                    i = context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), str, context.getPackageName());
                } else {
                    i = -1;
                }
                if (i == -1) {
                    if (attributeValue == null || attributeValue.length() <= 1) {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    } else {
                        i = Integer.parseInt(attributeValue.substring(1));
                    }
                }
                constraintSet.load(context, xmlPullParser);
                this.mConstraintSetMap.put(i, constraintSet);
                return;
            }
        }
    }
}
