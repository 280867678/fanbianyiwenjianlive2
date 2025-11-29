package cd;

import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.support.annotation.RestrictTo;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;

/* renamed from: cd.̗̙̗̙̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22977 {
    private final int mTheme;

    /* renamed from: ̙̗̖̖̗̙  reason: not valid java name and contains not printable characters */
    private final C22964 f69696;

    public C22977(@AbstractC22905 Context context) {
        this(context, DialogInterfaceC22978.m68731(context, 0));
    }

    public C22977(@AbstractC22905 Context context, @AbstractC22958 int i) {
        this.f69696 = new C22964(new ContextThemeWrapper(context, DialogInterfaceC22978.m68731(context, i)));
        this.mTheme = i;
    }

    @AbstractC22905
    public Context getContext() {
        return this.f69696.mContext;
    }

    /* renamed from: ̙̖̖̗  reason: not valid java name and contains not printable characters */
    public C22977 m73437(@AbstractC22962 int i) {
        C22964 r0 = this.f69696;
        r0.mTitle = r0.mContext.getText(i);
        return this;
    }

    /* renamed from: ̗̙ */
    public C22977 m68734(@AbstractC22926 CharSequence charSequence) {
        this.f69696.mTitle = charSequence;
        return this;
    }

    /* renamed from: ̗̖̙  reason: not valid java name and contains not printable characters */
    public C22977 m73433(@AbstractC22926 View view) {
        this.f69696.f69658 = view;
        return this;
    }

    /* renamed from: ̙̙̖̙  reason: not valid java name and contains not printable characters */
    public C22977 m73440(@AbstractC22962 int i) {
        C22964 r0 = this.f69696;
        r0.f69665 = r0.mContext.getText(i);
        return this;
    }

    /* renamed from: ̗̗ */
    public C22977 m68737(@AbstractC22926 CharSequence charSequence) {
        this.f69696.f69665 = charSequence;
        return this;
    }

    /* renamed from: ̙̖̖̖  reason: not valid java name and contains not printable characters */
    public C22977 m73436(@AbstractC22481 int i) {
        this.f69696.f69657 = i;
        return this;
    }

    /* renamed from: ̗̙ */
    public C22977 m68735(@AbstractC22926 Drawable drawable) {
        this.f69696.f69674 = drawable;
        return this;
    }

    /* renamed from: ̙̖̗̙  reason: not valid java name and contains not printable characters */
    public C22977 m73438(@AbstractC22377 int i) {
        TypedValue typedValue = new TypedValue();
        this.f69696.mContext.getTheme().resolveAttribute(i, typedValue, true);
        this.f69696.f69657 = typedValue.resourceId;
        return this;
    }

    /* renamed from: ̗ */
    public C22977 m68755(@AbstractC22962 int i, DialogInterface.OnClickListener onClickListener) {
        C22964 r0 = this.f69696;
        r0.f69654 = r0.mContext.getText(i);
        this.f69696.f69650 = onClickListener;
        return this;
    }

    /* renamed from: ̗ */
    public C22977 m68744(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        C22964 r0 = this.f69696;
        r0.f69654 = charSequence;
        r0.f69650 = onClickListener;
        return this;
    }

    /* renamed from: ̗̗ */
    public C22977 m68738(Drawable drawable) {
        this.f69696.f69664 = drawable;
        return this;
    }

    /* renamed from: ̖ */
    public C22977 m68760(@AbstractC22962 int i, DialogInterface.OnClickListener onClickListener) {
        C22964 r0 = this.f69696;
        r0.f69663 = r0.mContext.getText(i);
        this.f69696.f69673 = onClickListener;
        return this;
    }

    /* renamed from: ̖ */
    public C22977 m68758(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        C22964 r0 = this.f69696;
        r0.f69663 = charSequence;
        r0.f69673 = onClickListener;
        return this;
    }

    /* renamed from: ̗̖ */
    public C22977 m68740(Drawable drawable) {
        this.f69696.f69662 = drawable;
        return this;
    }

    /* renamed from: ̗̙ */
    public C22977 m68736(@AbstractC22962 int i, DialogInterface.OnClickListener onClickListener) {
        C22964 r0 = this.f69696;
        r0.f69671 = r0.mContext.getText(i);
        this.f69696.f69649 = onClickListener;
        return this;
    }

    /* renamed from: ̗̙ */
    public C22977 m68733(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        C22964 r0 = this.f69696;
        r0.f69671 = charSequence;
        r0.f69649 = onClickListener;
        return this;
    }

    /* renamed from: ̖̙ */
    public C22977 m68757(Drawable drawable) {
        this.f69696.f69669 = drawable;
        return this;
    }

    /* renamed from: ̗̖̖  reason: not valid java name and contains not printable characters */
    public C22977 m73431(boolean z) {
        this.f69696.mCancelable = z;
        return this;
    }

    /* renamed from: ̗ */
    public C22977 m68753(DialogInterface.OnCancelListener onCancelListener) {
        this.f69696.f69672 = onCancelListener;
        return this;
    }

    /* renamed from: ̗ */
    public C22977 m68752(DialogInterface.OnDismissListener onDismissListener) {
        this.f69696.f69653 = onDismissListener;
        return this;
    }

    /* renamed from: ̗ */
    public C22977 m68751(DialogInterface.OnKeyListener onKeyListener) {
        this.f69696.f69647 = onKeyListener;
        return this;
    }

    /* renamed from: ̗̗ */
    public C22977 m68739(@AbstractC22312 int i, DialogInterface.OnClickListener onClickListener) {
        C22964 r0 = this.f69696;
        r0.f69661 = r0.mContext.getResources().getTextArray(i);
        this.f69696.f69652 = onClickListener;
        return this;
    }

    /* renamed from: ̗ */
    public C22977 m68742(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        C22964 r0 = this.f69696;
        r0.f69661 = charSequenceArr;
        r0.f69652 = onClickListener;
        return this;
    }

    /* renamed from: ̗ */
    public C22977 m68745(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        C22964 r0 = this.f69696;
        r0.mAdapter = listAdapter;
        r0.f69652 = onClickListener;
        return this;
    }

    /* renamed from: ̗ */
    public C22977 m68749(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
        C22964 r0 = this.f69696;
        r0.mCursor = cursor;
        r0.f69648 = str;
        r0.f69652 = onClickListener;
        return this;
    }

    /* renamed from: ̗ */
    public C22977 m68754(@AbstractC22312 int i, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        C22964 r0 = this.f69696;
        r0.f69661 = r0.mContext.getResources().getTextArray(i);
        C22964 r3 = this.f69696;
        r3.f69666 = onMultiChoiceClickListener;
        r3.f69660 = zArr;
        r3.f69643 = true;
        return this;
    }

    /* renamed from: ̗ */
    public C22977 m68741(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        C22964 r0 = this.f69696;
        r0.f69661 = charSequenceArr;
        r0.f69666 = onMultiChoiceClickListener;
        r0.f69660 = zArr;
        r0.f69643 = true;
        return this;
    }

    /* renamed from: ̗ */
    public C22977 m68748(Cursor cursor, String str, String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        C22964 r0 = this.f69696;
        r0.mCursor = cursor;
        r0.f69666 = onMultiChoiceClickListener;
        r0.f69670 = str;
        r0.f69648 = str2;
        r0.f69643 = true;
        return this;
    }

    /* renamed from: ̗ */
    public C22977 m68756(@AbstractC22312 int i, int i2, DialogInterface.OnClickListener onClickListener) {
        C22964 r0 = this.f69696;
        r0.f69661 = r0.mContext.getResources().getTextArray(i);
        C22964 r3 = this.f69696;
        r3.f69652 = onClickListener;
        r3.f69668 = i2;
        r3.f69667 = true;
        return this;
    }

    /* renamed from: ̗ */
    public C22977 m68750(Cursor cursor, int i, String str, DialogInterface.OnClickListener onClickListener) {
        C22964 r0 = this.f69696;
        r0.mCursor = cursor;
        r0.f69652 = onClickListener;
        r0.f69668 = i;
        r0.f69648 = str;
        r0.f69667 = true;
        return this;
    }

    /* renamed from: ̗ */
    public C22977 m68743(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
        C22964 r0 = this.f69696;
        r0.f69661 = charSequenceArr;
        r0.f69652 = onClickListener;
        r0.f69668 = i;
        r0.f69667 = true;
        return this;
    }

    /* renamed from: ̗ */
    public C22977 m68746(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
        C22964 r0 = this.f69696;
        r0.mAdapter = listAdapter;
        r0.f69652 = onClickListener;
        r0.f69668 = i;
        r0.f69667 = true;
        return this;
    }

    /* renamed from: ̗ */
    public C22977 m68747(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f69696.f69659 = onItemSelectedListener;
        return this;
    }

    /* renamed from: ̙̙̖̗  reason: not valid java name and contains not printable characters */
    public C22977 m73439(int i) {
        C22964 r0 = this.f69696;
        r0.mView = null;
        r0.f69678 = i;
        r0.f69656 = false;
        return this;
    }

    /* renamed from: ̗̖̗  reason: not valid java name and contains not printable characters */
    public C22977 m73432(View view) {
        C22964 r0 = this.f69696;
        r0.mView = view;
        r0.f69678 = 0;
        r0.f69656 = false;
        return this;
    }

    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    @Deprecated
    /* renamed from: ̖ */
    public C22977 m68759(View view, int i, int i2, int i3, int i4) {
        C22964 r0 = this.f69696;
        r0.mView = view;
        r0.f69678 = 0;
        r0.f69656 = true;
        r0.f69675 = i;
        r0.f69645 = i2;
        r0.f69677 = i3;
        r0.f69676 = i4;
        return this;
    }

    @Deprecated
    /* renamed from: ̗̗̙  reason: not valid java name and contains not printable characters */
    public C22977 m73435(boolean z) {
        this.f69696.f69651 = z;
        return this;
    }

    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: ̗̗̗  reason: not valid java name and contains not printable characters */
    public C22977 m73434(boolean z) {
        this.f69696.f69646 = z;
        return this;
    }

    /* renamed from: ̖̙̗̙̗  reason: not valid java name and contains not printable characters */
    public DialogInterfaceC22978 m73429() {
        DialogInterfaceC22978 r0 = new DialogInterfaceC22978(this.f69696.mContext, this.mTheme);
        this.f69696.m68769(r0.f69699);
        r0.setCancelable(this.f69696.mCancelable);
        if (this.f69696.mCancelable) {
            r0.setCanceledOnTouchOutside(true);
        }
        r0.setOnCancelListener(this.f69696.f69672);
        r0.setOnDismissListener(this.f69696.f69653);
        if (this.f69696.f69647 != null) {
            r0.setOnKeyListener(this.f69696.f69647);
        }
        return r0;
    }

    /* renamed from: ̖̙̙̖̗  reason: not valid java name and contains not printable characters */
    public DialogInterfaceC22978 m73430() {
        DialogInterfaceC22978 r0 = m73429();
        r0.show();
        return r0;
    }
}
