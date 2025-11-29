package com.opensource.svgaplayer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.util.HashMap;
import kotlin.AbstractC19199c;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19199c(m14071a = "This class has been deprecated from 2.4.0. We don't recommend you to use it.")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\f¨\u0006\r"}, m10020e = {"Lcom/opensource/svgaplayer/SVGAPlayer;", "Lcom/opensource/svgaplayer/SVGAImageView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "library_release"})
/* loaded from: classes3.dex */
public final class SVGAPlayer extends SVGAImageView {

    /* renamed from: a */
    private HashMap f38117a;

    @Override // com.opensource.svgaplayer.SVGAImageView
    /* renamed from: a */
    public View mo34528a(int i) {
        if (this.f38117a == null) {
            this.f38117a = new HashMap();
        }
        View view = (View) this.f38117a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f38117a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.opensource.svgaplayer.SVGAImageView
    /* renamed from: e */
    public void mo34527e() {
        HashMap hashMap = this.f38117a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAPlayer(@AbstractC21186d Context context) {
        super(context);
        C19563ae.m10736f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAPlayer(@AbstractC21186d Context context, @AbstractC21186d AttributeSet attrs) {
        super(context, attrs);
        C19563ae.m10736f(context, "context");
        C19563ae.m10736f(attrs, "attrs");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAPlayer(@AbstractC21186d Context context, @AbstractC21186d AttributeSet attrs, int i) {
        super(context, attrs, i);
        C19563ae.m10736f(context, "context");
        C19563ae.m10736f(attrs, "attrs");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAPlayer(@AbstractC21186d Context context, @AbstractC21186d AttributeSet attrs, int i, int i2) {
        super(context, attrs, i, i2);
        C19563ae.m10736f(context, "context");
        C19563ae.m10736f(attrs, "attrs");
    }
}
