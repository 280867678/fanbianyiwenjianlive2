package com.niming.weipa.notice;

import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.NoticeMessage;

/* renamed from: com.niming.weipa.notice.b */
/* loaded from: classes2.dex */
public class NoticeMessageFragment extends AbstractC4808a {

    /* renamed from: j */
    private NoticeMessage f27113j;

    /* renamed from: k */
    private TextView f27114k;

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_notice_message;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: a */
    public static NoticeMessageFragment m8763a(NoticeMessage noticeMessage) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("message", noticeMessage);
        NoticeMessageFragment bVar = new NoticeMessageFragment();
        bVar.setArguments(bundle);
        return bVar;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo6871h() {
        super.mo6871h();
        this.f27113j = (NoticeMessage) getArguments().getSerializable("message");
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        this.f27114k = (TextView) view.findViewById(R.id.tv_des_text);
        this.f27114k.setText(this.f27113j.getMessage());
        this.f27114k.setMovementMethod(LinkMovementMethod.getInstance());
        this.f27114k.setHighlightColor(0);
    }
}
