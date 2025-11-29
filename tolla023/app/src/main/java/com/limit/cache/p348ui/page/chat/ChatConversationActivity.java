package com.limit.cache.p348ui.page.chat;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseActivity;
import com.limit.cache.R$id;
import com.limit.cache.adapter.chat.ChatConversationAdapter;
import com.limit.cache.bean.ChatMessageEvent;
import com.limit.cache.bean.chat.msg.ReceiptItemBean;
import com.limit.cache.p343f.p344j.C5603h;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1478j;
import p426f.p430s.C7516p;
import p426f.p431t.C7529b;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.chat.ChatConversationActivity */
/* loaded from: classes.dex */
public class ChatConversationActivity extends BaseActivity {

    /* renamed from: u */
    private ChatConversationAdapter f24237u;

    /* renamed from: v */
    private final List<ReceiptItemBean> f24238v = new ArrayList();

    /* renamed from: com.limit.cache.ui.page.chat.ChatConversationActivity$a */
    /* loaded from: classes.dex */
    public static final class C5973a<T> implements Comparator<T> {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int m2041a;
            m2041a = C7529b.m2041a(Long.valueOf(((ReceiptItemBean) t2).getSend_time()), Long.valueOf(((ReceiptItemBean) t).getSend_time()));
            return m2041a;
        }
    }

    /* renamed from: Q0 */
    private final void m6837Q0() {
        int i = R$id.mRefresh;
        ((SmartRefreshLayout) findViewById(i)).m5264N(new AbstractC6545g() { // from class: com.limit.cache.ui.page.chat.a
            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
            /* renamed from: p */
            public final void mo5216p(AbstractC6532f abstractC6532f) {
                ChatConversationActivity.m6836R0(ChatConversationActivity.this, abstractC6532f);
            }
        });
        ((SmartRefreshLayout) findViewById(i)).m5269I(false);
        m15552L0(findViewById(R.id.toolbar));
        m15548P0("私信");
        this.f24237u = new ChatConversationAdapter();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        int i2 = R$id.rv_user_list_activity_chat_conversation;
        RecyclerView recyclerView = (RecyclerView) findViewById(i2);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = (RecyclerView) findViewById(i2);
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.setAdapter(this.f24237u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public static final void m6836R0(ChatConversationActivity chatConversationActivity, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(chatConversationActivity, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        chatConversationActivity.m6834T0();
    }

    /* renamed from: T0 */
    private final void m6834T0() {
        this.f24238v.clear();
        HashMap<Integer, ReceiptItemBean> m7809e = C5603h.f23433a.m7809e();
        if (m7809e != null) {
            for (Map.Entry<Integer, ReceiptItemBean> entry : m7809e.entrySet()) {
                this.f24238v.add(entry.getValue());
            }
        }
        List<ReceiptItemBean> list = this.f24238v;
        if (list.size() > 1) {
            C7516p.m2088s(list, new C5973a());
        }
        if (this.f24238v.isEmpty()) {
            ChatConversationAdapter chatConversationAdapter = this.f24237u;
            if (chatConversationAdapter != null) {
                chatConversationAdapter.setEmptyView(C1478j.m21690d(this, (RecyclerView) findViewById(R$id.rv_user_list_activity_chat_conversation)));
            }
        } else {
            ChatConversationAdapter chatConversationAdapter2 = this.f24237u;
            if (chatConversationAdapter2 != null) {
                chatConversationAdapter2.setNewData(this.f24238v);
            }
        }
        ((SmartRefreshLayout) findViewById(R$id.mRefresh)).m5242w();
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onChatMessageEvent(ChatMessageEvent chatMessageEvent) {
        m6834T0();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_chat_conversation);
        m6837Q0();
        C8162c.m177c().m164p(this);
        m6834T0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m6834T0();
    }
}
