package com.limit.cache.dialog;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.bean.BaseEntity;
import com.basics.frame.dialog.AbsDialogFragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.gyf.immersionbar.C5160h;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.adapter.msg.ChatRoomJoinAdapter;
import com.limit.cache.bean.chat.msg.ChatSearUInfoBean;
import com.limit.cache.bean.chat.msg.ReceiptUInfoBean;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p343f.p344j.C5603h;
import com.limit.cache.p346h.C5651b0;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6543e;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1493w;
import p397d.p398a.AbstractC7252g;
import p426f.C7487r;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class JoinRoomSearchDialog extends AbsDialogFragment {

    /* renamed from: a */
    private RecyclerView f23257a;

    /* renamed from: b */
    private ChatRoomJoinAdapter f23258b;

    /* renamed from: c */
    private EditText f23259c;

    /* renamed from: d */
    private SmartRefreshLayout f23260d;

    /* renamed from: e */
    private int f23261e = 1;

    /* renamed from: com.limit.cache.dialog.JoinRoomSearchDialog$a */
    /* loaded from: classes.dex */
    public static final class C5518a extends AbstractC5583c<ChatSearUInfoBean> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5518a(FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            JoinRoomSearchDialog.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            C7603l.m1980e(th, "e");
            SmartRefreshLayout smartRefreshLayout = JoinRoomSearchDialog.this.f23260d;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5247r();
            }
            ChatRoomJoinAdapter chatRoomJoinAdapter = JoinRoomSearchDialog.this.f23258b;
            if (chatRoomJoinAdapter == null) {
                return;
            }
            chatRoomJoinAdapter.setEmptyView(C1478j.m21690d(((AbsDialogFragment) JoinRoomSearchDialog.this).mContext, JoinRoomSearchDialog.this.f23257a));
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ChatSearUInfoBean chatSearUInfoBean) {
            List<ReceiptUInfoBean> members;
            List<ReceiptUInfoBean> members2;
            SmartRefreshLayout smartRefreshLayout;
            List<ReceiptUInfoBean> data;
            SmartRefreshLayout smartRefreshLayout2 = JoinRoomSearchDialog.this.f23260d;
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.m5247r();
            }
            C5651b0.m7694a(JoinRoomSearchDialog.this.requireActivity(), JoinRoomSearchDialog.this.f23259c);
            if ((chatSearUInfoBean == null || (members = chatSearUInfoBean.getMembers()) == null || !members.isEmpty()) ? false : true) {
                ChatRoomJoinAdapter chatRoomJoinAdapter = JoinRoomSearchDialog.this.f23258b;
                if ((chatRoomJoinAdapter == null || (data = chatRoomJoinAdapter.getData()) == null || !data.isEmpty()) ? false : true) {
                    ChatRoomJoinAdapter chatRoomJoinAdapter2 = JoinRoomSearchDialog.this.f23258b;
                    if (chatRoomJoinAdapter2 != null) {
                        chatRoomJoinAdapter2.setEmptyView(C1478j.m21690d(((AbsDialogFragment) JoinRoomSearchDialog.this).mContext, JoinRoomSearchDialog.this.f23257a));
                    }
                    smartRefreshLayout = JoinRoomSearchDialog.this.f23260d;
                    if (smartRefreshLayout == null) {
                        return;
                    }
                    smartRefreshLayout.m5269I(false);
                    return;
                }
            }
            if (!((chatSearUInfoBean == null || (members2 = chatSearUInfoBean.getMembers()) == null || !(members2.isEmpty() ^ true)) ? false : true)) {
                smartRefreshLayout = JoinRoomSearchDialog.this.f23260d;
                if (smartRefreshLayout == null) {
                    return;
                }
                smartRefreshLayout.m5269I(false);
                return;
            }
            JoinRoomSearchDialog.this.f23261e++;
            ChatRoomJoinAdapter chatRoomJoinAdapter3 = JoinRoomSearchDialog.this.f23258b;
            if (chatRoomJoinAdapter3 != null) {
                chatRoomJoinAdapter3.addData((Collection) chatSearUInfoBean.getMembers());
            }
            SmartRefreshLayout smartRefreshLayout3 = JoinRoomSearchDialog.this.f23260d;
            if (smartRefreshLayout3 == null) {
                return;
            }
            smartRefreshLayout3.m5269I(true);
        }
    }

    /* renamed from: U */
    private final C7487r m8100U() {
        ApplicationC5437b applicationC5437b;
        String str;
        EditText editText = this.f23259c;
        Editable editable = null;
        if (TextUtils.isEmpty(String.valueOf(editText == null ? null : editText.getText()))) {
            applicationC5437b = ApplicationC5437b.f23061h;
            str = "请输入用户名或者ID";
        } else {
            EditText editText2 = this.f23259c;
            String valueOf = String.valueOf(editText2 == null ? null : editText2.getText());
            int length = valueOf.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = C7603l.m1978g(valueOf.charAt(!z ? i : length), 32) <= 0;
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            if (valueOf.subSequence(i, length + 1).toString().length() >= 2) {
                EditText editText3 = this.f23259c;
                if (editText3 != null) {
                    editable = editText3.getText();
                }
                AbstractC7252g<BaseEntity<ChatSearUInfoBean>> m7955J0 = C5594i.m7839b().m7955J0(String.valueOf(editable), 20, this.f23261e);
                Context context = this.mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
                m7955J0.m2583k(C1493w.m21634f((RxAppCompatActivity) context)).mo2505d(new C5518a(requireActivity()));
                return C7487r.f29901a;
            }
            applicationC5437b = ApplicationC5437b.f23061h;
            str = "用户名或者ID长度为2-12字符";
        }
        C1467b0.m21713e(applicationC5437b, str);
        return C7487r.f29901a;
    }

    /* renamed from: V */
    private final void m8099V() {
        View findViewById = findViewById(R.id.recyclerView);
        Objects.requireNonNull(findViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        this.f23257a = (RecyclerView) findViewById;
        View findViewById2 = findViewById(R.id.iv_cancel);
        View findViewById3 = findViewById(R.id.et_title);
        Objects.requireNonNull(findViewById3, "null cannot be cast to non-null type android.widget.EditText");
        this.f23259c = (EditText) findViewById3;
        View findViewById4 = findViewById(R.id.bt_create);
        Objects.requireNonNull(findViewById4, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) findViewById4;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        this.f23258b = new ChatRoomJoinAdapter();
        RecyclerView recyclerView = this.f23257a;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = this.f23257a;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f23258b);
        }
        findViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.l
            {
                JoinRoomSearchDialog.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JoinRoomSearchDialog.m8098W(JoinRoomSearchDialog.this, view);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.o
            {
                JoinRoomSearchDialog.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JoinRoomSearchDialog.m8097X(JoinRoomSearchDialog.this, view);
            }
        });
        ChatRoomJoinAdapter chatRoomJoinAdapter = this.f23258b;
        if (chatRoomJoinAdapter == null) {
            return;
        }
        chatRoomJoinAdapter.setOnItemClickListener(C5560n.f23358a);
    }

    /* renamed from: W */
    public static final void m8098W(JoinRoomSearchDialog joinRoomSearchDialog, View view) {
        C7603l.m1980e(joinRoomSearchDialog, "this$0");
        joinRoomSearchDialog.dismiss();
    }

    /* renamed from: X */
    public static final void m8097X(JoinRoomSearchDialog joinRoomSearchDialog, View view) {
        List<ReceiptUInfoBean> data;
        C7603l.m1980e(joinRoomSearchDialog, "this$0");
        ChatRoomJoinAdapter chatRoomJoinAdapter = joinRoomSearchDialog.f23258b;
        if (chatRoomJoinAdapter != null && (data = chatRoomJoinAdapter.getData()) != null) {
            data.clear();
        }
        joinRoomSearchDialog.f23261e = 1;
        joinRoomSearchDialog.m8100U();
    }

    /* renamed from: Y */
    public static final void m8096Y(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(baseQuickAdapter, "adapter");
        ReceiptUInfoBean receiptUInfoBean = (ReceiptUInfoBean) baseQuickAdapter.getItem(i);
        if (receiptUInfoBean == null || C5603h.f23433a.m7807g(receiptUInfoBean.getId())) {
            return;
        }
        C1467b0.m21713e(ApplicationC5437b.f23061h, "邀请失败,请稍后再试");
    }

    /* renamed from: Z */
    private final void m8095Z() {
        m8099V();
        View findViewById = findViewById(R.id.mRefreshJoin);
        Objects.requireNonNull(findViewById, "null cannot be cast to non-null type com.scwang.smart.refresh.layout.SmartRefreshLayout");
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) findViewById;
        this.f23260d = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5267K(false);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f23260d;
        if (smartRefreshLayout2 == null) {
            return;
        }
        smartRefreshLayout2.m5265M(new AbstractC6543e() { // from class: com.limit.cache.dialog.m
            {
                JoinRoomSearchDialog.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
            /* renamed from: l */
            public final void mo5225l(AbstractC6532f abstractC6532f) {
                JoinRoomSearchDialog.m8094a0(JoinRoomSearchDialog.this, abstractC6532f);
            }
        });
    }

    /* renamed from: a0 */
    public static final void m8094a0(JoinRoomSearchDialog joinRoomSearchDialog, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(joinRoomSearchDialog, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        joinRoomSearchDialog.m8100U();
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected boolean canCancel() {
        return true;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getDialogStyle() {
        return R.style.friend_dialog;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getLayoutId() {
        return R.layout.dialog_join_room_search;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C5160h.m9299r0(this).m9355E();
        m8095Z();
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected void setWindowAttributes(Window window) {
        C7603l.m1980e(window, "window");
        Object systemService = requireContext().getSystemService("window");
        Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = displayMetrics.widthPixels;
        attributes.height = (displayMetrics.heightPixels * 2) / 3;
        attributes.gravity |= 80;
        window.setAttributes(attributes);
    }
}
