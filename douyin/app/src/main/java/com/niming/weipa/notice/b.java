package com.niming.weipa.notice;

import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.niming.weipa.base.a;
import com.niming.weipa.model.NoticeMessage;
import com.wechat.zeroone_twenty_five_0125.R;

/* compiled from: NoticeMessageFragment.java */
/* loaded from: classes2.dex */
public class b extends a {
    private NoticeMessage B0;
    private TextView C0;

    public static b a(NoticeMessage noticeMessage) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("message", noticeMessage);
        b bVar = new b();
        bVar.setArguments(bundle);
        return bVar;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return R.layout.fragment_notice_message;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void init() {
        super.init();
        this.B0 = (NoticeMessage) getArguments().getSerializable("message");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(View view) {
        super.a(view);
        this.C0 = (TextView) view.findViewById(R.id.tv_des_text);
        this.C0.setText(this.B0.getMessage());
        this.C0.setMovementMethod(LinkMovementMethod.getInstance());
        this.C0.setHighlightColor(0);
    }
}
