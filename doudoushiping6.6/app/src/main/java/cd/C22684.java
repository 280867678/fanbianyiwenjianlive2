package cd;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.p019v4.view.ViewCompat;
import android.support.p022v7.widget.AppCompatSpinner;
import android.support.p022v7.widget.ListPopupWindow;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.SpinnerAdapter;

/* renamed from: cd.̗̖̖̗̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22684 extends ListPopupWindow {
    ListAdapter mAdapter;

    /* renamed from: ̗̗̖̖̖̙̖  reason: not valid java name and contains not printable characters */
    private CharSequence f68642;

    /* renamed from: ̗̗̙̖̖̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AppCompatSpinner f68643;

    /* renamed from: ̗̗̙̙̖̖̖  reason: not valid java name and contains not printable characters */
    private final Rect f68644 = new Rect();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22684(AppCompatSpinner appCompatSpinner, Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f68643 = appCompatSpinner;
        setAnchorView(appCompatSpinner);
        setModal(true);
        setPromptPosition(0);
        setOnItemClickListener(new C22683(this, appCompatSpinner));
    }

    @Override // android.support.p022v7.widget.ListPopupWindow
    public void setAdapter(ListAdapter listAdapter) {
        super.setAdapter(listAdapter);
        this.mAdapter = listAdapter;
    }

    public CharSequence getHintText() {
        return this.f68642;
    }

    /* renamed from: ̙̗ */
    public void m69215(CharSequence charSequence) {
        this.f68642 = charSequence;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̙̙̙̗̗  reason: not valid java name and contains not printable characters */
    public void m73025() {
        Drawable background = getBackground();
        int i = 0;
        if (background != null) {
            background.getPadding(AppCompatSpinner.̖(this.f68643));
            i = C22584.m72963(this.f68643) ? AppCompatSpinner.̖(this.f68643).right : -AppCompatSpinner.̖(this.f68643).left;
        } else {
            Rect rect = AppCompatSpinner.̖(this.f68643);
            AppCompatSpinner.̖(this.f68643).right = 0;
            rect.left = 0;
        }
        int paddingLeft = this.f68643.getPaddingLeft();
        int paddingRight = this.f68643.getPaddingRight();
        int width = this.f68643.getWidth();
        if (AppCompatSpinner.̗̙(this.f68643) == -2) {
            int i2 = this.f68643.̗((SpinnerAdapter) this.mAdapter, getBackground());
            int i3 = (this.f68643.getContext().getResources().getDisplayMetrics().widthPixels - AppCompatSpinner.̖(this.f68643).left) - AppCompatSpinner.̖(this.f68643).right;
            if (i2 > i3) {
                i2 = i3;
            }
            setContentWidth(Math.max(i2, (width - paddingLeft) - paddingRight));
        } else if (AppCompatSpinner.̗̙(this.f68643) == -1) {
            setContentWidth((width - paddingLeft) - paddingRight);
        } else {
            setContentWidth(AppCompatSpinner.̗̙(this.f68643));
        }
        setHorizontalOffset(C22584.m72963(this.f68643) ? i + ((width - paddingRight) - getWidth()) : i + paddingLeft);
    }

    @Override // android.support.p022v7.widget.ListPopupWindow, android.support.p022v7.view.menu.ShowableListMenu
    public void show() {
        ViewTreeObserver viewTreeObserver;
        boolean isShowing = isShowing();
        m73025();
        setInputMethodMode(2);
        super.show();
        getListView().setChoiceMode(1);
        setSelection(this.f68643.getSelectedItemPosition());
        if (!isShowing && (viewTreeObserver = this.f68643.getViewTreeObserver()) != null) {
            ViewTreeObserver$OnGlobalLayoutListenerC22689 r1 = new ViewTreeObserver$OnGlobalLayoutListenerC22689(this);
            viewTreeObserver.addOnGlobalLayoutListener(r1);
            setOnDismissListener(new C22688(this, r1));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̙̗  reason: not valid java name and contains not printable characters */
    public boolean m73024(View view) {
        return ViewCompat.isAttachedToWindow(view) && view.getGlobalVisibleRect(this.f68644);
    }
}
