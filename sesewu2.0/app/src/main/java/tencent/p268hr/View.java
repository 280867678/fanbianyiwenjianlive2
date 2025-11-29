package tencent.p268hr;

import android.graphics.Rect;
import android.view.ViewTreeObserver;
import com.qq.ssw6.R;
import tencent.p455ns.Unit;
import tencent.p670uq.C5659d;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;
import tencent.p703vs.TypeIntrinsics;

/* renamed from: tencent.hr.a */
/* loaded from: classes.dex */
public final class View {

    /* compiled from: View.kt */
    /* renamed from: tencent.hr.a$a */
    /* loaded from: classes.dex */
    public static final class ViewTreeObserver$OnGlobalLayoutListenerC2346a implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ android.view.View $this_addKeyboardListener;

        public ViewTreeObserver$OnGlobalLayoutListenerC2346a(android.view.View view) {
            this.$this_addKeyboardListener = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (View.m8228a(this.$this_addKeyboardListener) < 0) {
                android.view.View view = this.$this_addKeyboardListener;
                view.setTag(R.id.kbl_origin_height, Integer.valueOf(view.getHeight()));
            }
            android.view.View view2 = this.$this_addKeyboardListener;
            Rect rect = new Rect();
            view2.getWindowVisibleDisplayFrame(rect);
            int height = rect.height();
            if (View.m8227b(this.$this_addKeyboardListener) < 0) {
                this.$this_addKeyboardListener.setTag(R.id.kbl_origin_visible_height, Integer.valueOf(height));
            }
            int b = View.m8227b(this.$this_addKeyboardListener) - height;
            Object tag = this.$this_addKeyboardListener.getTag(R.id.kbl_keyboard_opened);
            Boolean bool = Boolean.TRUE;
            if (!C5964j.m2157a(tag, bool) && b > C5659d.m2999e(100)) {
                Object tag2 = this.$this_addKeyboardListener.getTag(R.id.kbl_open_keyboard);
                TypeIntrinsics.m2144a(tag2, 1);
                AbstractC5675l lVar = (AbstractC5675l) tag2;
                if (lVar != null) {
                    Unit mVar = (Unit) lVar.mo49a(Integer.valueOf(b));
                }
                this.$this_addKeyboardListener.setTag(R.id.kbl_keyboard_opened, bool);
            }
            if (C5964j.m2157a(this.$this_addKeyboardListener.getTag(R.id.kbl_keyboard_opened), bool) && View.m8226c(this.$this_addKeyboardListener) > 0 && height - View.m8226c(this.$this_addKeyboardListener) > C5659d.m2999e(100)) {
                Object tag3 = this.$this_addKeyboardListener.getTag(R.id.kbl_close_keyboard);
                TypeIntrinsics.m2144a(tag3, 1);
                AbstractC5675l lVar2 = (AbstractC5675l) tag3;
                if (lVar2 != null) {
                    Unit mVar2 = (Unit) lVar2.mo49a(Integer.valueOf(View.m8228a(this.$this_addKeyboardListener)));
                }
                this.$this_addKeyboardListener.setTag(R.id.kbl_keyboard_opened, Boolean.FALSE);
            }
            this.$this_addKeyboardListener.setTag(R.id.kbl_visible_height, Integer.valueOf(height));
        }
    }

    /* renamed from: a */
    public static final int m8228a(android.view.View view) {
        Object tag = view.getTag(R.id.kbl_origin_height);
        if (tag instanceof Integer) {
            return ((Number) tag).intValue();
        }
        return -1;
    }

    /* renamed from: b */
    public static final int m8227b(android.view.View view) {
        Object tag = view.getTag(R.id.kbl_origin_visible_height);
        if (tag instanceof Integer) {
            return ((Number) tag).intValue();
        }
        return -1;
    }

    /* renamed from: c */
    public static final int m8226c(android.view.View view) {
        Object tag = view.getTag(R.id.kbl_visible_height);
        if (tag instanceof Integer) {
            return ((Number) tag).intValue();
        }
        return -1;
    }

    /* renamed from: d */
    public static final void m8225d(android.view.View view) {
        Object tag = view.getTag(R.id.kbl_keyboard_listener);
        Boolean bool = Boolean.TRUE;
        if (!C5964j.m2157a(tag, bool)) {
            int height = view.getHeight();
            if (height > 0) {
                view.setTag(R.id.kbl_origin_height, Integer.valueOf(height));
                view.setTag(R.id.kbl_origin_visible_height, Integer.valueOf(height));
            }
            view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC2346a(view));
            view.setTag(R.id.kbl_keyboard_listener, bool);
        }
    }
}
