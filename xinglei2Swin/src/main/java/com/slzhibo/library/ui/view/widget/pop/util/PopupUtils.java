package com.slzhibo.library.ui.view.widget.pop.util;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import androidx.core.view.GravityCompat;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupSDK;
import java.util.List;

public class PopupUtils {
    public static <I, O> O cast(I r1, java.lang.Class<O> r2, O... r3) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.slzhibo.library.ui.view.widget.pop.util.PopupUtils.cast(java.lang.Object, java.lang.Class, java.lang.Object[]):O
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        if (r1 == 0) goto L_0x0012;
        r0 = r1.getClass();
        r0 = r2.isAssignableFrom(r0);
        if (r0 == 0) goto L_0x0012;
        r1 = r2.cast(r1);
        return r1;
        if (r3 == 0) goto L_0x001b;
        r1 = r3.length;
        if (r1 <= 0) goto L_0x001b;
        r1 = 0;
        r1 = r3[r1];
        return r1;
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.pop.util.PopupUtils.cast(java.lang.Object, java.lang.Class, java.lang.Object[]):O");
    }

    public static boolean isBackgroundInvalidated(Drawable drawable) {
        if (drawable != null) {
            if (!(drawable instanceof ColorDrawable) || ((ColorDrawable) drawable).getColor() != null) {
                return null;
            }
        }
        return true;
    }

    public static View clearViewFromParent(View view) {
        if (view == null) {
            return view;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
        return view;
    }

    public static boolean isListEmpty(List<?> list) {
        if (list != null) {
            if (list.size() > null) {
                return null;
            }
        }
        return true;
    }

    public static Activity getActivity(Context context) {
        return getActivity(context, true);
    }

    public static Activity getActivity(Context context, boolean z) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        int i = 0;
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (i > 20) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
            i++;
        }
        return z ? BasePopupSDK.getInstance().getTopActivity() : null;
    }

    public static float range(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f, f3));
    }

    public static double range(double d, double d2, double d3) {
        return Math.max(d2, Math.min(d, d3));
    }

    public static int range(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i, i3));
    }

    public static long range(long j, long j2, long j3) {
        return Math.max(j2, Math.min(j, j3));
    }

    public static long getAnimationDuration(Animation animation, long j) {
        if (animation == null) {
            return j;
        }
        long duration = animation.getDuration();
        if (duration >= 0) {
            j = duration;
        }
        return j;
    }

    public static long getAnimatorDuration(Animator animator, long j) {
        if (animator == null) {
            return j;
        }
        long duration;
        if (animator instanceof AnimatorSet) {
            AnimatorSet animatorSet = (AnimatorSet) animator;
            duration = animatorSet.getDuration();
            if (duration < 0) {
                animator = animatorSet.getChildAnimations().iterator();
                while (animator.hasNext()) {
                    duration = Math.max(duration, ((Animator) animator.next()).getDuration());
                }
            }
        } else {
            duration = animator.getDuration();
        }
        if (duration >= 0) {
            j = duration;
        }
        return j;
    }

    public static boolean isActivityAlive(Activity activity) {
        boolean z = false;
        if (activity == null) {
            return false;
        }
        if (VERSION.SDK_INT < 17) {
            return activity.isFinishing() ^ 1;
        }
        if (!activity.isFinishing() && activity.isDestroyed() == null) {
            z = true;
        }
        return z;
    }

    public static String gravityToString(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        String str = " | ";
        if ((i & 119) == 119) {
            stringBuilder.append("FILL");
            stringBuilder.append(str);
        } else {
            if ((i & 112) == 112) {
                stringBuilder.append("FILL_VERTICAL");
                stringBuilder.append(str);
            } else {
                if ((i & 48) == 48) {
                    stringBuilder.append("TOP");
                    stringBuilder.append(str);
                }
                if ((i & 80) == 80) {
                    stringBuilder.append("BOTTOM");
                    stringBuilder.append(str);
                }
            }
            if ((i & 7) == 7) {
                stringBuilder.append("FILL_HORIZONTAL");
                stringBuilder.append(str);
            } else {
                if ((i & GravityCompat.START) == GravityCompat.START) {
                    stringBuilder.append("START");
                    stringBuilder.append(str);
                } else if ((i & 3) == 3) {
                    stringBuilder.append("LEFT");
                    stringBuilder.append(str);
                }
                if ((i & GravityCompat.END) == GravityCompat.END) {
                    stringBuilder.append("END");
                    stringBuilder.append(str);
                } else if ((i & 5) == 5) {
                    stringBuilder.append("RIGHT");
                    stringBuilder.append(str);
                }
            }
        }
        if ((i & 17) == 17) {
            stringBuilder.append("CENTER");
            stringBuilder.append(str);
        } else {
            if ((i & 112) == 16) {
                stringBuilder.append("CENTER_VERTICAL");
                stringBuilder.append(str);
            }
            if ((i & 7) == 1) {
                stringBuilder.append("CENTER_HORIZONTAL");
                stringBuilder.append(str);
            }
        }
        if (stringBuilder.length() == 0) {
            stringBuilder.append("NO GRAVITY");
            stringBuilder.append(str);
        }
        if ((i & 268435456) == 268435456) {
            stringBuilder.append("DISPLAY_CLIP_VERTICAL");
            stringBuilder.append(str);
        }
        if ((i & 16777216) == 16777216) {
            stringBuilder.append("DISPLAY_CLIP_HORIZONTAL");
            stringBuilder.append(str);
        }
        stringBuilder.delete(stringBuilder.length() - 3, stringBuilder.length());
        return stringBuilder.toString();
    }

    public static <T> T requireNonNull(T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }

    public static java.lang.String getString(@androidx.annotation.StringRes int r1, java.lang.Object... r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r1 != 0) goto L_0x0004;
    L_0x0002:
        r1 = 0;
        return r1;
    L_0x0004:
        r0 = com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupSDK.getApplication();	 Catch:{ Exception -> 0x0011 }
        r0 = r0.getResources();	 Catch:{ Exception -> 0x0011 }
        r1 = r0.getString(r1, r2);	 Catch:{ Exception -> 0x0011 }
        return r1;
    L_0x0011:
        r1 = "";
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.pop.util.PopupUtils.getString(int, java.lang.Object[]):java.lang.String");
    }
}
