package com.limit.cache.p348ui.fragment.chat;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.ApplicationC3387b;
import com.basics.frame.base.BaseFragment;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.msg.ChatRoomMsgAdapter;
import com.limit.cache.bean.ChatMessageEvent;
import com.limit.cache.bean.ChatUserEvent;
import com.limit.cache.bean.chat.msg.ReceiptBean;
import com.limit.cache.bean.chat.msg.ReceiptItemBean;
import com.limit.cache.bean.chat.msg.ReceiptUInfoBean;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.p344j.C5599e;
import com.limit.cache.p343f.p344j.C5603h;
import com.limit.cache.p343f.p344j.EnumC5595a;
import com.limit.cache.p343f.p344j.EnumC5596b;
import com.limit.cache.p346h.C5672n;
import com.limit.cache.p348ui.page.chat.C5987i;
import com.p490wr.p491xf0493707.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1474g;
import p426f.AbstractC7472e;
import p426f.C7474g;
import p426f.C7487r;
import p426f.p429c0.C7465q;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.chat.ChatRoomMsgFragment */
/* loaded from: classes.dex */
public final class ChatRoomMsgFragment extends BaseFragment {

    /* renamed from: c */
    public static final C5784a f23873c = new C5784a(null);

    /* renamed from: d */
    private List<ReceiptItemBean> f23874d = new ArrayList();

    /* renamed from: e */
    private ChatRoomMsgAdapter f23875e;

    /* renamed from: f */
    private boolean f23876f;

    /* renamed from: g */
    private boolean f23877g;

    /* renamed from: h */
    private final AbstractC7472e f23878h;

    /* renamed from: i */
    private final AbstractC7472e f23879i;

    /* renamed from: j */
    private final AbstractC7472e f23880j;

    /* renamed from: com.limit.cache.ui.fragment.chat.ChatRoomMsgFragment$a */
    /* loaded from: classes.dex */
    public static final class C5784a {
        private C5784a() {
        }

        public /* synthetic */ C5784a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final ChatRoomMsgFragment m7127a(int i, ReceiptBean receiptBean, String str) {
            ChatRoomMsgFragment chatRoomMsgFragment = new ChatRoomMsgFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("idGroup", i);
            bundle.putSerializable("bean", receiptBean);
            bundle.putString("adminId", str);
            C7487r c7487r = C7487r.f29901a;
            chatRoomMsgFragment.setArguments(bundle);
            return chatRoomMsgFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.chat.ChatRoomMsgFragment$b */
    /* loaded from: classes.dex */
    public /* synthetic */ class C5785b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f23881a;

        static {
            int[] iArr = new int[EnumC5596b.values().length];
            iArr[EnumC5596b.ADD.ordinal()] = 1;
            iArr[EnumC5596b.LEAVE.ordinal()] = 2;
            iArr[EnumC5596b.REMOVE.ordinal()] = 3;
            iArr[EnumC5596b.MUTE.ordinal()] = 4;
            iArr[EnumC5596b.OPEN_MUTE.ordinal()] = 5;
            f23881a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.chat.ChatRoomMsgFragment$c */
    /* loaded from: classes.dex */
    public static final class C5786c extends AbstractC7605m implements AbstractC7567a<String> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5786c() {
            super(0);
            ChatRoomMsgFragment.this = r1;
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: d */
        public final String mo851b() {
            String string;
            Bundle arguments = ChatRoomMsgFragment.this.getArguments();
            return (arguments == null || (string = arguments.getString("adminId")) == null) ? "" : string;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.chat.ChatRoomMsgFragment$d */
    /* loaded from: classes.dex */
    public static final class C5787d extends AbstractC7605m implements AbstractC7567a<Integer> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5787d() {
            super(0);
            ChatRoomMsgFragment.this = r1;
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Integer mo851b() {
            return Integer.valueOf(m7125d());
        }

        /* renamed from: d */
        public final int m7125d() {
            Bundle arguments = ChatRoomMsgFragment.this.getArguments();
            if (arguments == null) {
                return 0;
            }
            return arguments.getInt("idGroup");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.chat.ChatRoomMsgFragment$e */
    /* loaded from: classes.dex */
    public static final class C5788e extends AbstractC7605m implements AbstractC7567a<ReceiptBean> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5788e() {
            super(0);
            ChatRoomMsgFragment.this = r1;
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: d */
        public final ReceiptBean mo851b() {
            Bundle arguments = ChatRoomMsgFragment.this.getArguments();
            Serializable serializable = arguments == null ? null : arguments.getSerializable("bean");
            Objects.requireNonNull(serializable, "null cannot be cast to non-null type com.limit.cache.bean.chat.msg.ReceiptBean");
            return (ReceiptBean) serializable;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.chat.ChatRoomMsgFragment$f */
    /* loaded from: classes.dex */
    public static final class C5789f extends AbstractC7605m implements AbstractC7567a<C7487r> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5789f() {
            super(0);
            ChatRoomMsgFragment.this = r1;
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ C7487r mo851b() {
            m7123d();
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m7123d() {
            ChatRoomMsgFragment.this.requireActivity().finish();
        }
    }

    public ChatRoomMsgFragment() {
        AbstractC7472e m2205a;
        AbstractC7472e m2205a2;
        AbstractC7472e m2205a3;
        m2205a = C7474g.m2205a(new C5787d());
        this.f23878h = m2205a;
        m2205a2 = C7474g.m2205a(new C5788e());
        this.f23879i = m2205a2;
        m2205a3 = C7474g.m2205a(new C5786c());
        this.f23880j = m2205a3;
    }

    /* renamed from: O */
    private final String m7148O() {
        return (String) this.f23880j.getValue();
    }

    /* renamed from: P */
    private final int m7147P() {
        return ((Number) this.f23878h.getValue()).intValue();
    }

    /* renamed from: Q */
    private final ReceiptBean m7146Q() {
        return (ReceiptBean) this.f23879i.getValue();
    }

    /* renamed from: S */
    private final void m7145S(ReceiptItemBean receiptItemBean) {
        if (receiptItemBean.getType() != EnumC5595a.HINT) {
            receiptItemBean.setType(C7603l.m1984a(ApplicationC3387b.f13696a.m15538h().getUserId(), String.valueOf(receiptItemBean.getFrom_id())) ? EnumC5595a.SEND : EnumC5595a.RECEIVE);
        }
        this.f23874d.add(receiptItemBean);
        ChatRoomMsgAdapter chatRoomMsgAdapter = this.f23875e;
        if (chatRoomMsgAdapter != null) {
            chatRoomMsgAdapter.setNewData(this.f23874d);
        }
        if (!this.f23877g) {
            View view = getView();
            Integer num = null;
            RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.rv_chat_list));
            if (recyclerView == null) {
                return;
            }
            ChatRoomMsgAdapter chatRoomMsgAdapter2 = this.f23875e;
            if (chatRoomMsgAdapter2 != null) {
                num = Integer.valueOf(chatRoomMsgAdapter2.getItemCount() - 1);
            }
            C7603l.m1982c(num);
            recyclerView.m24750m1(num.intValue());
        }
    }

    @SuppressLint({"ClickableViewAccessibility", "SetTextI18n"})
    /* renamed from: T */
    private final void m7144T() {
        final C5987i m6786N = C5987i.m6786N(requireActivity());
        View view = getView();
        View view2 = null;
        C5987i m6770p = m6786N.m6770p((LinearLayout) (view == null ? null : view.findViewById(R$id.llContent)));
        View view3 = getView();
        C5987i m6767s = m6770p.m6767s((LinearLayout) (view3 == null ? null : view3.findViewById(R$id.rlEmotion)));
        View view4 = getView();
        C5987i m6765u = m6767s.m6765u((Button) (view4 == null ? null : view4.findViewById(R$id.ivSend)));
        View view5 = getView();
        C5987i m6769q = m6765u.m6769q((EditText) (view5 == null ? null : view5.findViewById(R$id.et_content)));
        View view6 = getView();
        C5987i m6771o = m6769q.m6771o((RelativeLayout) (view6 == null ? null : view6.findViewById(R$id.bottom_layout)));
        View view7 = getView();
        m6771o.m6766t((ImageView) (view7 == null ? null : view7.findViewById(R$id.ivEmo))).m6768r();
        View view8 = getView();
        View findViewById = view8 == null ? null : view8.findViewById(R$id.rv_chat_list);
        C7603l.m1982c(findViewById);
        ((RecyclerView) findViewById).addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.limit.cache.ui.fragment.chat.e
            {
                ChatRoomMsgFragment.this = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view9, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                ChatRoomMsgFragment.m7143U(ChatRoomMsgFragment.this, view9, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
        View view9 = getView();
        ((RecyclerView) (view9 == null ? null : view9.findViewById(R$id.rv_chat_list))).setOnTouchListener(new View.OnTouchListener() { // from class: com.limit.cache.ui.fragment.chat.a
            {
                ChatRoomMsgFragment.this = this;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view10, MotionEvent motionEvent) {
                boolean m7141W;
                m7141W = ChatRoomMsgFragment.m7141W(ChatRoomMsgFragment.this, m6786N, view10, motionEvent);
                return m7141W;
            }
        });
        View view10 = getView();
        if (view10 != null) {
            view2 = view10.findViewById(R$id.ivSend);
        }
        ((Button) view2).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.chat.b
            {
                ChatRoomMsgFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view11) {
                ChatRoomMsgFragment.m7140X(ChatRoomMsgFragment.this, view11);
            }
        });
    }

    /* renamed from: U */
    public static final void m7143U(ChatRoomMsgFragment chatRoomMsgFragment, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        C7603l.m1980e(chatRoomMsgFragment, "this$0");
        if (i4 < i8) {
            View view2 = chatRoomMsgFragment.getView();
            View findViewById = view2 == null ? null : view2.findViewById(R$id.rv_chat_list);
            C7603l.m1982c(findViewById);
            ((RecyclerView) findViewById).post(new Runnable() { // from class: com.limit.cache.ui.fragment.chat.d
                {
                    ChatRoomMsgFragment.this = chatRoomMsgFragment;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ChatRoomMsgFragment.m7142V(ChatRoomMsgFragment.this);
                }
            });
        }
    }

    /* renamed from: V */
    public static final void m7142V(ChatRoomMsgFragment chatRoomMsgFragment) {
        C7603l.m1980e(chatRoomMsgFragment, "this$0");
        ChatRoomMsgAdapter chatRoomMsgAdapter = chatRoomMsgFragment.f23875e;
        if (chatRoomMsgAdapter != null) {
            View view = null;
            Integer valueOf = chatRoomMsgAdapter == null ? null : Integer.valueOf(chatRoomMsgAdapter.getItemCount());
            C7603l.m1982c(valueOf);
            if (valueOf.intValue() <= 0 || chatRoomMsgFragment.f23877g) {
                return;
            }
            View view2 = chatRoomMsgFragment.getView();
            if (view2 != null) {
                view = view2.findViewById(R$id.rv_chat_list);
            }
            C7603l.m1982c(view);
            ChatRoomMsgAdapter chatRoomMsgAdapter2 = chatRoomMsgFragment.f23875e;
            C7603l.m1982c(chatRoomMsgAdapter2);
            ((RecyclerView) view).m24750m1(chatRoomMsgAdapter2.getItemCount() - 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
        if (r4 != 2) goto L6;
     */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m7141W(ChatRoomMsgFragment chatRoomMsgFragment, C5987i c5987i, View view, MotionEvent motionEvent) {
        C7603l.m1980e(chatRoomMsgFragment, "this$0");
        C7603l.m1980e(motionEvent, "event");
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                chatRoomMsgFragment.f23877g = false;
            }
            return false;
        }
        chatRoomMsgFragment.f23877g = true;
        c5987i.m6760z(false);
        c5987i.m6798B();
        View view2 = chatRoomMsgFragment.getView();
        View view3 = null;
        View findViewById = view2 == null ? null : view2.findViewById(R$id.et_content);
        C7603l.m1982c(findViewById);
        ((EditText) findViewById).clearFocus();
        View view4 = chatRoomMsgFragment.getView();
        if (view4 != null) {
            view3 = view4.findViewById(R$id.ivEmo);
        }
        C7603l.m1982c(view3);
        ((ImageView) view3).setImageResource(R.mipmap.ic_emoji);
        return false;
    }

    /* renamed from: X */
    public static final void m7140X(ChatRoomMsgFragment chatRoomMsgFragment, View view) {
        C7603l.m1980e(chatRoomMsgFragment, "this$0");
        chatRoomMsgFragment.m7129i0();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: Y */
    private final void m7139Y() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        this.f23875e = new ChatRoomMsgAdapter(this.f23874d, m7148O());
        View view = getView();
        Integer num = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.rv_chat_list));
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setNestedScrollingEnabled(true);
        }
        ChatRoomMsgAdapter chatRoomMsgAdapter = this.f23875e;
        C7603l.m1982c(chatRoomMsgAdapter);
        View view2 = getView();
        chatRoomMsgAdapter.bindToRecyclerView((RecyclerView) (view2 == null ? null : view2.findViewById(R$id.rv_chat_list)));
        List<ReceiptItemBean> chatlog = m7146Q().getData().getChatlog();
        C7603l.m1981d(chatlog, "mReceiptBean.data.chatlog");
        this.f23874d = chatlog;
        for (ReceiptItemBean receiptItemBean : chatlog) {
            if (receiptItemBean.getType() != EnumC5595a.HINT) {
                receiptItemBean.setType(C7603l.m1984a(ApplicationC3387b.f13696a.m15538h().getUserId(), String.valueOf(receiptItemBean.getFrom_id())) ? EnumC5595a.SEND : EnumC5595a.RECEIVE);
            }
        }
        ChatRoomMsgAdapter chatRoomMsgAdapter2 = this.f23875e;
        C7603l.m1982c(chatRoomMsgAdapter2);
        chatRoomMsgAdapter2.setNewData(this.f23874d);
        ChatRoomMsgAdapter chatRoomMsgAdapter3 = this.f23875e;
        if ((chatRoomMsgAdapter3 == null ? null : Integer.valueOf(chatRoomMsgAdapter3.getItemCount())) != null) {
            ChatRoomMsgAdapter chatRoomMsgAdapter4 = this.f23875e;
            Integer valueOf = chatRoomMsgAdapter4 == null ? null : Integer.valueOf(chatRoomMsgAdapter4.getItemCount());
            C7603l.m1982c(valueOf);
            if (valueOf.intValue() <= 1 || this.f23877g) {
                return;
            }
            View view3 = getView();
            RecyclerView recyclerView2 = (RecyclerView) (view3 == null ? null : view3.findViewById(R$id.rv_chat_list));
            if (recyclerView2 == null) {
                return;
            }
            ChatRoomMsgAdapter chatRoomMsgAdapter5 = this.f23875e;
            if (chatRoomMsgAdapter5 != null) {
                num = Integer.valueOf(chatRoomMsgAdapter5.getItemCount() - 1);
            }
            C7603l.m1982c(num);
            recyclerView2.m24750m1(num.intValue());
        }
    }

    /* renamed from: Z */
    private final void m7138Z() {
        m7139Y();
        View view = getView();
        ((RelativeLayout) (view == null ? null : view.findViewById(R$id.rly_msg_no_read_fragment_chat_room_msg))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.chat.c
            {
                ChatRoomMsgFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatRoomMsgFragment.m7137a0(ChatRoomMsgFragment.this, view2);
            }
        });
    }

    /* renamed from: a0 */
    public static final void m7137a0(ChatRoomMsgFragment chatRoomMsgFragment, View view) {
        C7603l.m1980e(chatRoomMsgFragment, "this$0");
        Context requireContext = chatRoomMsgFragment.requireContext();
        C7603l.m1981d(requireContext, "requireContext()");
        C5477j.m8314b(requireContext);
    }

    /* renamed from: g0 */
    private final void m7131g0() {
        C5599e c5599e = C5599e.f23422a;
        int m7835a = c5599e.m7835a();
        View view = getView();
        c5599e.m7831e((TextView) (view == null ? null : view.findViewById(R$id.tv_msg_activity_chat_user)), Integer.valueOf(m7835a));
    }

    /* renamed from: h0 */
    private final void m7130h0(Integer num) {
        ArrayList arrayList = new ArrayList();
        for (ReceiptItemBean receiptItemBean : this.f23874d) {
            int from_id = receiptItemBean.getFrom_id();
            if (num == null || from_id != num.intValue()) {
                arrayList.add(receiptItemBean);
            }
        }
        this.f23874d = arrayList;
        ChatRoomMsgAdapter chatRoomMsgAdapter = this.f23875e;
        if (chatRoomMsgAdapter != null) {
            chatRoomMsgAdapter.setNewData(arrayList);
        }
        if (!this.f23877g) {
            View view = getView();
            Integer num2 = null;
            RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.rv_chat_list));
            if (recyclerView == null) {
                return;
            }
            ChatRoomMsgAdapter chatRoomMsgAdapter2 = this.f23875e;
            if (chatRoomMsgAdapter2 != null) {
                num2 = Integer.valueOf(chatRoomMsgAdapter2.getItemCount() - 1);
            }
            C7603l.m1982c(num2);
            recyclerView.m24750m1(num2.intValue());
        }
    }

    /* renamed from: i0 */
    private final void m7129i0() {
        CharSequence m2212u0;
        View view = getView();
        View view2 = null;
        String obj = ((EditText) (view == null ? null : view.findViewById(R$id.et_content))).getText().toString();
        if (this.f23876f) {
            C5672n.f23530a.m7655l(requireActivity(), "提示\n", "你已经被管理员禁言\n", "关闭");
            return;
        }
        Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.CharSequence");
        m2212u0 = C7465q.m2212u0(obj);
        if (TextUtils.isEmpty(m2212u0.toString())) {
            C1467b0.m21713e(requireContext(), "不能发送空消息");
        } else if (!C5603h.f23433a.m7803k(m7147P(), obj)) {
            C5672n.f23530a.m7654m(requireActivity(), "提示\n", "发送失败,请退出聊天室重试\n", "关闭", new C5789f());
        } else {
            View view3 = getView();
            if (view3 != null) {
                view2 = view3.findViewById(R$id.et_content);
            }
            ((EditText) view2).setText("");
        }
    }

    /* renamed from: j0 */
    private final void m7128j0() {
        EditText editText;
        String str;
        View view = null;
        if (this.f23876f) {
            View view2 = getView();
            if (view2 != null) {
                view = view2.findViewById(R$id.et_content);
            }
            editText = (EditText) view;
            str = "禁言中,可联系管理员解禁";
        } else {
            View view3 = getView();
            if (view3 != null) {
                view = view3.findViewById(R$id.et_content);
            }
            editText = (EditText) view;
            str = "和大家聊聊吧";
        }
        editText.setHint(str);
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onChatMessageEvent(ChatMessageEvent chatMessageEvent) {
        ReceiptItemBean bean;
        boolean z = false;
        if (chatMessageEvent != null && (bean = chatMessageEvent.getBean()) != null && bean.getRoom_id() == m7147P()) {
            z = true;
        }
        if (z) {
            m7145S(chatMessageEvent.getBean());
        }
        m7131g0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0082, code lost:
        if (r6 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0121, code lost:
        r4 = java.lang.Integer.valueOf(r6.getId());
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0129, code lost:
        m7130h0(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x012c, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00cf, code lost:
        if (r6 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x011e, code lost:
        if (r6 == null) goto L30;
     */
    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onChatUserEvent(ChatUserEvent chatUserEvent) {
        ReceiptUInfoBean bean;
        if (chatUserEvent != null && chatUserEvent.getRoomID() == m7147P()) {
            int i = C5785b.f23881a[chatUserEvent.getType().ordinal()];
            if (i == 1 || i == 2) {
                return;
            }
            Integer num = null;
            if (i == 3) {
                ReceiptUInfoBean bean2 = chatUserEvent.getBean();
                if (C7603l.m1984a(String.valueOf(bean2 == null ? null : Integer.valueOf(bean2.getId())), ApplicationC5437b.f23061h.m15538h().getUserId())) {
                    requireActivity().finish();
                } else {
                    EnumC5595a enumC5595a = EnumC5595a.HINT;
                    ReceiptUInfoBean bean3 = chatUserEvent.getBean();
                    m7145S(new ReceiptItemBean(enumC5595a, C7603l.m1974k(bean3 == null ? null : bean3.getNick_name(), " 被管理员踢出群聊")));
                }
                bean = chatUserEvent.getBean();
            } else if (i == 4) {
                ReceiptUInfoBean bean4 = chatUserEvent.getBean();
                if (C7603l.m1984a(String.valueOf(bean4 == null ? null : Integer.valueOf(bean4.getId())), ApplicationC5437b.f23061h.m15538h().getUserId())) {
                    this.f23876f = true;
                }
                m7128j0();
                EnumC5595a enumC5595a2 = EnumC5595a.HINT;
                ReceiptUInfoBean bean5 = chatUserEvent.getBean();
                m7145S(new ReceiptItemBean(enumC5595a2, C7603l.m1974k(bean5 == null ? null : bean5.getNick_name(), " 被管理员禁言")));
                bean = chatUserEvent.getBean();
            } else if (i != 5) {
                C1474g.f6864a.m21704a(chatUserEvent.toString());
            } else {
                ReceiptUInfoBean bean6 = chatUserEvent.getBean();
                if (C7603l.m1984a(String.valueOf(bean6 == null ? null : Integer.valueOf(bean6.getId())), ApplicationC5437b.f23061h.m15538h().getUserId())) {
                    this.f23876f = false;
                }
                m7128j0();
                EnumC5595a enumC5595a3 = EnumC5595a.HINT;
                ReceiptUInfoBean bean7 = chatUserEvent.getBean();
                m7145S(new ReceiptItemBean(enumC5595a3, C7603l.m1974k(bean7 == null ? null : bean7.getNick_name(), "被管理员解除禁言")));
                bean = chatUserEvent.getBean();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_chat_room_msg, viewGroup, false);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        m7138Z();
        C8162c.m177c().m164p(this);
        m7144T();
        this.f23876f = m7146Q().getData().getIs_say() == 0;
        m7131g0();
        m7128j0();
    }
}
