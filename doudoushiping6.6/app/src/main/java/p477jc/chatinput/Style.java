package p477jc.chatinput;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0239m;
import android.support.annotation.AbstractC0240n;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.content.ContextCompat;
import android.util.AttributeSet;

/* renamed from: jc.chatinput.Style */
/* loaded from: classes.dex */
public abstract class Style {
    protected AttributeSet attrs;
    protected Context mContext;
    protected Resources resources;

    /* JADX INFO: Access modifiers changed from: protected */
    public Style(Context context, AttributeSet attributeSet) {
        this.mContext = context;
        this.attrs = attributeSet;
        this.resources = context.getResources();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int getDimension(@AbstractC0240n int i) {
        return this.resources.getDimensionPixelSize(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int getColor(@AbstractC0239m int i) {
        return ContextCompat.getColor(this.mContext, i);
    }

    protected final Drawable getDrawable(@AbstractC0242p int i) {
        return ContextCompat.getDrawable(this.mContext, i);
    }

    protected final Drawable getVectorDrawable(@AbstractC0242p int i) {
        return this.resources.getDrawable(i);
    }
}
