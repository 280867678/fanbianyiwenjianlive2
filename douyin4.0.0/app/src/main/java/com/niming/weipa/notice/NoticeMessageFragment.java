package com.niming.weipa.notice;

import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.NoticeMessage;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.notice.b */
/* loaded from: classes2.dex */
public class NoticeMessageFragment extends AbstractC5212a {

    /* renamed from: j */
    private NoticeMessage f29416j;

    /* renamed from: k */
    private TextView f29417k;

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_notice_message;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: a */
    public static NoticeMessageFragment m11058a(NoticeMessage noticeMessage) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("message", noticeMessage);
        NoticeMessageFragment bVar = new NoticeMessageFragment();
        bVar.setArguments(bundle);
        return bVar;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
        super.mo7810h();
        this.f29416j = (NoticeMessage) getArguments().getSerializable("message");
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(View view) {
        super.mo6934a(view);
        this.f29417k = (TextView) view.findViewById(R.id.tv_des_text);
        this.f29417k.setText(this.f29416j.getMessage());
        this.f29417k.setMovementMethod(LinkMovementMethod.getInstance());
        this.f29417k.setHighlightColor(0);
    }
}
