package com.qq.ssw.v2.invite.p005ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p223gd.InviteResultContent;
import tencent.p703vs.C5964j;

/* compiled from: InviteResultContentView.kt */
/* renamed from: com.qq.ssw.v2.invite.ui.InviteResultContentView */
/* loaded from: classes.dex */
public final class InviteResultContentView extends ConstraintLayout {

    /* renamed from: r */
    public Map<Integer, View> f2679r;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InviteResultContentView(Context context) {
        this(context, null, 0);
        C5964j.m2153e(context, UContent.f3484Q);
    }

    /* renamed from: s */
    public View m11620s(int i) {
        Map<Integer, View> map = this.f2679r;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        if (findViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void setInviteContent(InviteResultContent aVar) {
        C5964j.m2153e(aVar, "inviteResultContent");
        String i = C5964j.m2149i(aVar.f9875a, aVar.f9876b);
        SpannableString spannableString = new SpannableString(i);
        spannableString.setSpan(new RelativeSizeSpan(0.6f), aVar.f9875a.length(), i.length(), 0);
        ((TextView) m11620s(R.id.invite_content_top)).setText(spannableString);
        ((TextView) m11620s(R.id.invite_content_bottom)).setText(aVar.f9877c);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InviteResultContentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C5964j.m2153e(context, UContent.f3484Q);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InviteResultContentView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C5964j.m2153e(context, UContent.f3484Q);
        this.f2679r = new LinkedHashMap();
        ViewGroup.inflate(context, R.layout.invite_result_content_view, this);
    }
}
