package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.annotation.TargetApi;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.transitionseverywhere.Transition.TransitionListenerAdapter;
import java.util.Map;

@TargetApi(14)
public class ChangeText extends Transition {
    public static final int CHANGE_BEHAVIOR_IN = 2;
    public static final int CHANGE_BEHAVIOR_KEEP = 0;
    public static final int CHANGE_BEHAVIOR_OUT = 1;
    public static final int CHANGE_BEHAVIOR_OUT_IN = 3;
    private static final String LOG_TAG = "TextChange";
    private static final String PROPNAME_TEXT = "android:textchange:text";
    private static final String PROPNAME_TEXT_COLOR = "android:textchange:textColor";
    private static final String PROPNAME_TEXT_SELECTION_END = "android:textchange:textSelectionEnd";
    private static final String PROPNAME_TEXT_SELECTION_START = "android:textchange:textSelectionStart";
    private static final String[] sTransitionProperties = new String[]{PROPNAME_TEXT, PROPNAME_TEXT_SELECTION_START, PROPNAME_TEXT_SELECTION_END};
    private int mChangeBehavior = 0;

    public ChangeText setChangeBehavior(int i) {
        if (i >= 0 && i <= 3) {
            this.mChangeBehavior = i;
        }
        return this;
    }

    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    public int getChangeBehavior() {
        return this.mChangeBehavior;
    }

    private void captureValues(TransitionValues transitionValues) {
        View view = transitionValues.view;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            transitionValues.values.put(PROPNAME_TEXT, textView.getText());
            if (textView instanceof EditText) {
                transitionValues.values.put(PROPNAME_TEXT_SELECTION_START, Integer.valueOf(textView.getSelectionStart()));
                transitionValues.values.put(PROPNAME_TEXT_SELECTION_END, Integer.valueOf(textView.getSelectionEnd()));
            }
            if (this.mChangeBehavior > 0) {
                transitionValues.values.put(PROPNAME_TEXT_COLOR, Integer.valueOf(textView.getCurrentTextColor()));
            }
        }
    }

    public void captureStartValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    public void captureEndValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        Transition transition = this;
        TransitionValues transitionValues3 = transitionValues;
        TransitionValues transitionValues4 = transitionValues2;
        if (!(transitionValues3 == null || transitionValues4 == null || !(transitionValues3.view instanceof TextView))) {
            View view = transitionValues4.view;
            if (view instanceof TextView) {
                int intValue;
                int intValue2;
                int i;
                int intValue3;
                int i2;
                int i3;
                final TextView textView = (TextView) view;
                Map map = transitionValues3.values;
                Map map2 = transitionValues4.values;
                String str = PROPNAME_TEXT;
                String str2 = "";
                CharSequence charSequence = map.get(str) != null ? (CharSequence) map.get(str) : str2;
                CharSequence charSequence2 = map2.get(str) != null ? (CharSequence) map2.get(str) : str2;
                boolean z = textView instanceof EditText;
                int i4 = -1;
                if (z) {
                    str2 = PROPNAME_TEXT_SELECTION_START;
                    intValue = map.get(str2) != null ? ((Integer) map.get(str2)).intValue() : -1;
                    String str3 = PROPNAME_TEXT_SELECTION_END;
                    intValue2 = map.get(str3) != null ? ((Integer) map.get(str3)).intValue() : intValue;
                    if (map2.get(str2) != null) {
                        i4 = ((Integer) map2.get(str2)).intValue();
                    }
                    i = i4;
                    intValue3 = map2.get(str3) != null ? ((Integer) map2.get(str3)).intValue() : i4;
                    i2 = intValue;
                    i3 = intValue2;
                } else {
                    i2 = -1;
                    i3 = -1;
                    i = -1;
                    intValue3 = -1;
                }
                if (charSequence.equals(charSequence2)) {
                    return null;
                }
                Animator ofFloat;
                final int i5;
                Animator animator;
                final TextView textView2;
                final CharSequence charSequence3;
                final int i6;
                final CharSequence charSequence4;
                final int i7;
                final int i8;
                if (transition.mChangeBehavior != 2) {
                    textView.setText(charSequence);
                    if (z) {
                        setSelection((EditText) textView, i2, i3);
                    }
                }
                final CharSequence charSequence5;
                final TextView textView3;
                final CharSequence charSequence6;
                if (transition.mChangeBehavior == 0) {
                    ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                    charSequence5 = charSequence;
                    textView3 = textView;
                    charSequence6 = charSequence2;
                    intValue = i;
                    i5 = intValue3;
                    ofFloat.addListener(new AnimatorListenerAdapter() {
                        public void onAnimationEnd(Animator animator) {
                            if (charSequence5.equals(textView3.getText()) != null) {
                                textView3.setText(charSequence6);
                                animator = textView3;
                                if (animator instanceof EditText) {
                                    ChangeText.this.setSelection((EditText) animator, intValue, i5);
                                }
                            }
                        }
                    });
                    transitionValues2 = i2;
                    transitionValues = i3;
                    i5 = 0;
                } else {
                    int i9;
                    int i10;
                    int i11;
                    Animator animator2;
                    str = PROPNAME_TEXT_COLOR;
                    final int intValue4 = ((Integer) map.get(str)).intValue();
                    i5 = ((Integer) map2.get(str)).intValue();
                    int i12 = transition.mChangeBehavior;
                    if (i12 != 3) {
                        if (i12 != 1) {
                            i9 = i5;
                            transitionValues2 = i2;
                            transitionValues = i3;
                            ofFloat = null;
                            i2 = 3;
                            i10 = 1;
                            intValue4 = transition.mChangeBehavior;
                            if (intValue4 != i2) {
                                if (intValue4 == 2) {
                                    i11 = i9;
                                    animator2 = null;
                                    if (ofFloat == null && animator2 != null) {
                                        Animator animatorSet = new AnimatorSet();
                                        animatorSet.playSequentially(new Animator[]{ofFloat, animator2});
                                        animator = animatorSet;
                                        i5 = i11;
                                        textView2 = textView;
                                        charSequence3 = charSequence2;
                                        i6 = i;
                                        intValue = intValue3;
                                        charSequence4 = charSequence;
                                        i7 = transitionValues2;
                                        i8 = transitionValues;
                                        addListener(new TransitionListenerAdapter() {
                                            int mPausedColor = null;

                                            public void onTransitionPause(Transition transition) {
                                                if (ChangeText.this.mChangeBehavior != 2) {
                                                    textView2.setText(charSequence3);
                                                    transition = textView2;
                                                    if (transition instanceof EditText) {
                                                        ChangeText.this.setSelection((EditText) transition, i6, intValue);
                                                    }
                                                }
                                                if (ChangeText.this.mChangeBehavior > null) {
                                                    this.mPausedColor = textView2.getCurrentTextColor();
                                                    textView2.setTextColor(i5);
                                                }
                                            }

                                            public void onTransitionResume(Transition transition) {
                                                if (ChangeText.this.mChangeBehavior != 2) {
                                                    textView2.setText(charSequence4);
                                                    transition = textView2;
                                                    if (transition instanceof EditText) {
                                                        ChangeText.this.setSelection((EditText) transition, i7, i8);
                                                    }
                                                }
                                                if (ChangeText.this.mChangeBehavior > null) {
                                                    textView2.setTextColor(this.mPausedColor);
                                                }
                                            }
                                        });
                                        return animator;
                                    } else if (ofFloat == null) {
                                        i5 = i11;
                                    } else {
                                        i5 = i11;
                                        animator = animator2;
                                        textView2 = textView;
                                        charSequence3 = charSequence2;
                                        i6 = i;
                                        intValue = intValue3;
                                        charSequence4 = charSequence;
                                        i7 = transitionValues2;
                                        i8 = transitionValues;
                                        addListener(/* anonymous class already generated */);
                                        return animator;
                                    }
                                }
                            }
                            animator2 = ValueAnimator.ofInt(new int[]{0, 255});
                            i11 = i9;
                            animator2.addUpdateListener(new AnimatorUpdateListener() {
                                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    textView.setTextColor((((((Integer) valueAnimator.getAnimatedValue()).intValue() << 24) | (Color.red(i11) << 16)) | (Color.green(i11) << 8)) | Color.red(i11));
                                }
                            });
                            animator2.addListener(new AnimatorListenerAdapter() {
                                public void onAnimationCancel(Animator animator) {
                                    textView.setTextColor(i11);
                                }
                            });
                            if (ofFloat == null) {
                            }
                            if (ofFloat == null) {
                                i5 = i11;
                                animator = animator2;
                                textView2 = textView;
                                charSequence3 = charSequence2;
                                i6 = i;
                                intValue = intValue3;
                                charSequence4 = charSequence;
                                i7 = transitionValues2;
                                i8 = transitionValues;
                                addListener(/* anonymous class already generated */);
                                return animator;
                            }
                            i5 = i11;
                        }
                    }
                    Animator ofInt = ValueAnimator.ofInt(new int[]{255, 0});
                    ofInt.addUpdateListener(new AnimatorUpdateListener() {
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            valueAnimator = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                            TextView textView = textView;
                            valueAnimator <<= 24;
                            int i = intValue4;
                            textView.setTextColor(((valueAnimator | (16711680 & i)) | (MotionEventCompat.ACTION_POINTER_INDEX_MASK & i)) | (i & 255));
                        }
                    });
                    AnonymousClass3 anonymousClass3 = r0;
                    charSequence5 = charSequence;
                    transitionValues = i3;
                    Animator animator3 = ofInt;
                    textView3 = textView;
                    transitionValues2 = i2;
                    i2 = 3;
                    charSequence6 = charSequence2;
                    i10 = 1;
                    intValue = i;
                    i9 = i5;
                    i5 = intValue3;
                    intValue2 = i9;
                    AnonymousClass3 anonymousClass32 = new AnimatorListenerAdapter() {
                        public void onAnimationEnd(Animator animator) {
                            if (charSequence5.equals(textView3.getText()) != null) {
                                textView3.setText(charSequence6);
                                animator = textView3;
                                if (animator instanceof EditText) {
                                    ChangeText.this.setSelection((EditText) animator, intValue, i5);
                                }
                            }
                            textView3.setTextColor(intValue2);
                        }
                    };
                    animator3.addListener(anonymousClass3);
                    ofFloat = animator3;
                    intValue4 = transition.mChangeBehavior;
                    if (intValue4 != i2) {
                        if (intValue4 == 2) {
                            i11 = i9;
                            animator2 = null;
                            if (ofFloat == null) {
                            }
                            if (ofFloat == null) {
                                i5 = i11;
                            } else {
                                i5 = i11;
                                animator = animator2;
                                textView2 = textView;
                                charSequence3 = charSequence2;
                                i6 = i;
                                intValue = intValue3;
                                charSequence4 = charSequence;
                                i7 = transitionValues2;
                                i8 = transitionValues;
                                addListener(/* anonymous class already generated */);
                                return animator;
                            }
                        }
                    }
                    animator2 = ValueAnimator.ofInt(new int[]{0, 255});
                    i11 = i9;
                    animator2.addUpdateListener(/* anonymous class already generated */);
                    animator2.addListener(/* anonymous class already generated */);
                    if (ofFloat == null) {
                    }
                    if (ofFloat == null) {
                        i5 = i11;
                        animator = animator2;
                        textView2 = textView;
                        charSequence3 = charSequence2;
                        i6 = i;
                        intValue = intValue3;
                        charSequence4 = charSequence;
                        i7 = transitionValues2;
                        i8 = transitionValues;
                        addListener(/* anonymous class already generated */);
                        return animator;
                    }
                    i5 = i11;
                }
                animator = ofFloat;
                textView2 = textView;
                charSequence3 = charSequence2;
                i6 = i;
                intValue = intValue3;
                charSequence4 = charSequence;
                i7 = transitionValues2;
                i8 = transitionValues;
                addListener(/* anonymous class already generated */);
                return animator;
            }
        }
        return null;
    }

    private void setSelection(EditText editText, int i, int i2) {
        if (i >= 0 && i2 >= 0) {
            editText.setSelection(i, i2);
        }
    }
}
