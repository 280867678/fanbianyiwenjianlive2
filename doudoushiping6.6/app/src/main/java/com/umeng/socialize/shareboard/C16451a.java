package com.umeng.socialize.shareboard;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.alipay.sdk.util.C2794j;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.utils.C16505d;
import com.umeng.socialize.utils.ShareBoardlistener;
import java.util.List;

/* renamed from: com.umeng.socialize.shareboard.a */
/* loaded from: classes5.dex */
public class C16451a extends PopupWindow {

    /* renamed from: a */
    private C16455b f51547a;

    public C16451a(Context context, List<C16458d> list) {
        this(context, list, null);
    }

    public C16451a(Context context, List<C16458d> list, C16455b bVar) {
        super(context);
        setWindowLayoutMode(-1, -1);
        boolean z = context.getResources().getConfiguration().orientation == 2;
        bVar = bVar == null ? new C16455b() : bVar;
        this.f51547a = bVar;
        bVar.m22759a(z);
        UMActionFrame uMActionFrame = new UMActionFrame(context);
        uMActionFrame.m22777a(list, bVar);
        uMActionFrame.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        uMActionFrame.setDismissListener(new PopupWindow.OnDismissListener() { // from class: com.umeng.socialize.shareboard.a.1
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                C16451a.this.dismiss();
            }
        });
        setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.umeng.socialize.shareboard.a.2
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                PopupWindow.OnDismissListener b = C16451a.this.f51547a != null ? C16451a.this.f51547a.m22758b() : null;
                if (b != null) {
                    b.onDismiss();
                }
            }
        });
        setContentView(uMActionFrame);
        setFocusable(true);
        m22768a(context, bVar);
    }

    /* renamed from: a */
    private void m22768a(Context context, C16455b bVar) {
        if (context != null && bVar != null) {
            String str = "0";
            String str2 = bVar.f51588o == C16455b.f51567c ? str : "1";
            str = null;
            if (bVar.f51590q != C16455b.f51568d) {
                if (bVar.f51590q == C16455b.f51569e) {
                    str = "1";
                } else if (bVar.f51590q == C16455b.f51570f) {
                    str = bVar.f51591r != 0 ? "2" : "3";
                }
            }
            if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str)) {
                C16505d.m22547f(context, str + C2794j.f5764b + str2);
            }
        }
    }

    /* renamed from: a */
    public void m22766a(final ShareBoardlistener shareBoardlistener) {
        if (this.f51547a != null) {
            this.f51547a.m22761a(new ShareBoardlistener() { // from class: com.umeng.socialize.shareboard.a.3
                @Override // com.umeng.socialize.utils.ShareBoardlistener
                /* renamed from: a */
                public void mo22600a(C16458d dVar, SHARE_MEDIA share_media) {
                    C16451a.this.setOnDismissListener(null);
                    C16451a.this.dismiss();
                    ShareBoardlistener shareBoardlistener2 = shareBoardlistener;
                    if (shareBoardlistener2 != null) {
                        shareBoardlistener2.mo22600a(dVar, share_media);
                    }
                }
            });
        }
    }
}
