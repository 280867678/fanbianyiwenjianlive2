package com.limit.cache.p348ui.fragment.chat;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseFragment;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.msg.ChatRoomUserAdapter;
import com.limit.cache.bean.ChatUserEvent;
import com.limit.cache.bean.chat.msg.ReceiptBean;
import com.limit.cache.bean.chat.msg.ReceiptUInfoBean;
import com.limit.cache.p343f.p344j.EnumC5596b;
import com.p490wr.p491xf0493707.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p426f.AbstractC7472e;
import p426f.C7474g;
import p426f.C7487r;
import p426f.p430s.C7516p;
import p426f.p431t.C7529b;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.C7614v;

/* renamed from: com.limit.cache.ui.fragment.chat.ChatRoomUserFragment */
/* loaded from: classes.dex */
public final class ChatRoomUserFragment extends BaseFragment {

    /* renamed from: c */
    public static final C5790a f23886c = new C5790a(null);

    /* renamed from: d */
    private View f23887d;

    /* renamed from: e */
    private List<ReceiptUInfoBean> f23888e = new ArrayList();

    /* renamed from: f */
    private RecyclerView f23889f;

    /* renamed from: g */
    private ChatRoomUserAdapter f23890g;

    /* renamed from: h */
    private final AbstractC7472e f23891h;

    /* renamed from: i */
    private final AbstractC7472e f23892i;

    /* renamed from: j */
    private final AbstractC7472e f23893j;

    /* renamed from: com.limit.cache.ui.fragment.chat.ChatRoomUserFragment$a */
    /* loaded from: classes.dex */
    public static final class C5790a {
        private C5790a() {
        }

        public /* synthetic */ C5790a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final ChatRoomUserFragment m7117a(int i, ReceiptBean receiptBean, String str) {
            ChatRoomUserFragment chatRoomUserFragment = new ChatRoomUserFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("idGroup", i);
            bundle.putString("admin_id", str);
            bundle.putSerializable("bean", receiptBean);
            C7487r c7487r = C7487r.f29901a;
            chatRoomUserFragment.setArguments(bundle);
            return chatRoomUserFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.chat.ChatRoomUserFragment$b */
    /* loaded from: classes.dex */
    public /* synthetic */ class C5791b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f23894a;

        static {
            int[] iArr = new int[EnumC5596b.values().length];
            iArr[EnumC5596b.REMOVE.ordinal()] = 1;
            iArr[EnumC5596b.MUTE.ordinal()] = 2;
            iArr[EnumC5596b.OPEN_MUTE.ordinal()] = 3;
            iArr[EnumC5596b.ADD.ordinal()] = 4;
            iArr[EnumC5596b.LEAVE.ordinal()] = 5;
            iArr[EnumC5596b.LIST.ordinal()] = 6;
            f23894a = iArr;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.chat.ChatRoomUserFragment$c */
    /* loaded from: classes.dex */
    static final class C5792c extends AbstractC7605m implements AbstractC7567a<String> {
        C5792c() {
            super(0);
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: d */
        public final String mo851b() {
            String string;
            Bundle arguments = ChatRoomUserFragment.this.getArguments();
            return (arguments == null || (string = arguments.getString("admin_id")) == null) ? "" : string;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.chat.ChatRoomUserFragment$d */
    /* loaded from: classes.dex */
    public static final class C5793d<T> implements Comparator<T> {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int m2041a;
            m2041a = C7529b.m2041a(Integer.valueOf(((ReceiptUInfoBean) t2).getIs_admin()), Integer.valueOf(((ReceiptUInfoBean) t).getIs_admin()));
            return m2041a;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.chat.ChatRoomUserFragment$e */
    /* loaded from: classes.dex */
    public static final class C5794e<T> implements Comparator<T> {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int m2041a;
            m2041a = C7529b.m2041a(Integer.valueOf(((ReceiptUInfoBean) t2).getIs_admin()), Integer.valueOf(((ReceiptUInfoBean) t).getIs_admin()));
            return m2041a;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.chat.ChatRoomUserFragment$f */
    /* loaded from: classes.dex */
    static final class C5795f extends AbstractC7605m implements AbstractC7567a<Integer> {
        C5795f() {
            super(0);
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Integer mo851b() {
            return Integer.valueOf(m7115d());
        }

        /* renamed from: d */
        public final int m7115d() {
            Bundle arguments = ChatRoomUserFragment.this.getArguments();
            if (arguments == null) {
                return 0;
            }
            return arguments.getInt("idGroup");
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.chat.ChatRoomUserFragment$g */
    /* loaded from: classes.dex */
    static final class C5796g extends AbstractC7605m implements AbstractC7567a<ReceiptBean> {
        C5796g() {
            super(0);
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: d */
        public final ReceiptBean mo851b() {
            Bundle arguments = ChatRoomUserFragment.this.getArguments();
            Serializable serializable = arguments == null ? null : arguments.getSerializable("bean");
            Objects.requireNonNull(serializable, "null cannot be cast to non-null type com.limit.cache.bean.chat.msg.ReceiptBean");
            return (ReceiptBean) serializable;
        }
    }

    public ChatRoomUserFragment() {
        AbstractC7472e m2205a;
        AbstractC7472e m2205a2;
        AbstractC7472e m2205a3;
        m2205a = C7474g.m2205a(new C5795f());
        this.f23891h = m2205a;
        m2205a2 = C7474g.m2205a(new C5792c());
        this.f23892i = m2205a2;
        m2205a3 = C7474g.m2205a(new C5796g());
        this.f23893j = m2205a3;
    }

    /* renamed from: O */
    private final String m7122O() {
        return (String) this.f23892i.getValue();
    }

    /* renamed from: P */
    private final int m7121P() {
        return ((Number) this.f23891h.getValue()).intValue();
    }

    /* renamed from: Q */
    private final ReceiptBean m7120Q() {
        return (ReceiptBean) this.f23893j.getValue();
    }

    /* renamed from: S */
    private final void m7119S(ChatUserEvent chatUserEvent) {
        ArrayList arrayList;
        ReceiptUInfoBean bean;
        if (chatUserEvent != null) {
            switch (C5791b.f23894a[chatUserEvent.getType().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    for (ReceiptUInfoBean receiptUInfoBean : this.f23888e) {
                        int id = receiptUInfoBean.getId();
                        ReceiptUInfoBean bean2 = chatUserEvent.getBean();
                        if (!(bean2 != null && id == bean2.getId())) {
                            arrayList.add(receiptUInfoBean);
                        }
                    }
                    this.f23888e = arrayList;
                    break;
                case 2:
                    for (ReceiptUInfoBean receiptUInfoBean2 : this.f23888e) {
                        int id2 = receiptUInfoBean2.getId();
                        ReceiptUInfoBean bean3 = chatUserEvent.getBean();
                        if (bean3 != null && id2 == bean3.getId()) {
                            receiptUInfoBean2.setIs_say(0);
                        }
                    }
                    break;
                case 3:
                    for (ReceiptUInfoBean receiptUInfoBean3 : this.f23888e) {
                        int id3 = receiptUInfoBean3.getId();
                        ReceiptUInfoBean bean4 = chatUserEvent.getBean();
                        if (bean4 != null && id3 == bean4.getId()) {
                            receiptUInfoBean3.setIs_say(1);
                        }
                    }
                    break;
                case 4:
                    boolean z = false;
                    for (ReceiptUInfoBean receiptUInfoBean4 : this.f23888e) {
                        ReceiptUInfoBean bean5 = chatUserEvent.getBean();
                        if (bean5 != null && bean5.getId() == receiptUInfoBean4.getId()) {
                            z = true;
                        }
                    }
                    if (!z && (bean = chatUserEvent.getBean()) != null) {
                        this.f23888e.add(bean);
                        break;
                    }
                    break;
                case 5:
                    arrayList = new ArrayList();
                    for (ReceiptUInfoBean receiptUInfoBean5 : this.f23888e) {
                        int id4 = receiptUInfoBean5.getId();
                        ReceiptUInfoBean bean6 = chatUserEvent.getBean();
                        if (!(bean6 != null && id4 == bean6.getId())) {
                            arrayList.add(receiptUInfoBean5);
                        }
                    }
                    this.f23888e = arrayList;
                    break;
                case 6:
                    List<ReceiptUInfoBean> list = chatUserEvent.getList();
                    Objects.requireNonNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.limit.cache.bean.chat.msg.ReceiptUInfoBean>");
                    this.f23888e = C7614v.m1956b(list);
                    break;
            }
            List<ReceiptUInfoBean> list2 = this.f23888e;
            if (list2.size() > 1) {
                C7516p.m2088s(list2, new C5793d());
            }
            ChatRoomUserAdapter chatRoomUserAdapter = this.f23890g;
            if (chatRoomUserAdapter == null) {
                return;
            }
            chatRoomUserAdapter.setNewData(this.f23888e);
        }
    }

    /* renamed from: T */
    private final void m7118T() {
        this.f23889f = (RecyclerView) requireView().findViewById(R$id.rly_fragment_chat_user_msg);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        this.f23890g = new ChatRoomUserAdapter(m7121P(), C7603l.m1984a(m7122O(), ApplicationC5437b.f23061h.m15538h().getUserId()), m7122O());
        RecyclerView recyclerView = this.f23889f;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setNestedScrollingEnabled(false);
        }
        ChatRoomUserAdapter chatRoomUserAdapter = this.f23890g;
        C7603l.m1982c(chatRoomUserAdapter);
        chatRoomUserAdapter.bindToRecyclerView(this.f23889f);
        List<ReceiptUInfoBean> clients_list = m7120Q().getData().getClients_list();
        C7603l.m1981d(clients_list, "mReceiptBean.data.clients_list");
        this.f23888e = clients_list;
        if (clients_list.size() > 1) {
            C7516p.m2088s(clients_list, new C5794e());
        }
        ChatRoomUserAdapter chatRoomUserAdapter2 = this.f23890g;
        C7603l.m1982c(chatRoomUserAdapter2);
        chatRoomUserAdapter2.setNewData(this.f23888e);
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onChatUserEvent(ChatUserEvent chatUserEvent) {
        boolean z = false;
        if (chatUserEvent != null && chatUserEvent.getRoomID() == m7121P()) {
            z = true;
        }
        if (z) {
            m7119S(chatUserEvent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_chat_user_msg, viewGroup, false);
        this.f23887d = inflate;
        return inflate;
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
        m7118T();
        C8162c.m177c().m164p(this);
    }
}
