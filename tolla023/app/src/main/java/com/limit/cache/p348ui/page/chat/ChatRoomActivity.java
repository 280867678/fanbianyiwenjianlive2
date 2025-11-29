package com.limit.cache.p348ui.page.chat;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0557j;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.gyf.immersionbar.C5160h;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5415u;
import com.limit.cache.bean.ChatNoJoinRoomEvent;
import com.limit.cache.bean.chat.ChatRoomBean;
import com.limit.cache.bean.chat.msg.ReceiptBean;
import com.limit.cache.bean.chat.msg.ReceiptDataBean;
import com.limit.cache.dialog.JoinRoomSearchDialog;
import com.limit.cache.p343f.p344j.C5603h;
import com.limit.cache.p346h.C5651b0;
import com.limit.cache.p346h.C5672n;
import com.limit.cache.p348ui.fragment.chat.ChatRoomMsgFragment;
import com.limit.cache.p348ui.fragment.chat.ChatRoomUserFragment;
import com.limit.cache.p348ui.widget.DragBtnView;
import com.p490wr.p491xf0493707.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1457d;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.chat.ChatRoomActivity */
/* loaded from: classes.dex */
public final class ChatRoomActivity extends BaseActivity {

    /* renamed from: u */
    private ReceiptBean f24239u;

    /* renamed from: v */
    private ChatRoomBean f24240v;

    /* renamed from: w */
    private int f24241w;

    /* renamed from: x */
    private JoinRoomSearchDialog f24242x;

    /* renamed from: com.limit.cache.ui.page.chat.ChatRoomActivity$a */
    /* loaded from: classes.dex */
    public static final class C5974a implements ViewPager.AbstractC0835j {

        /* renamed from: a */
        final /* synthetic */ List<String> f24243a;

        /* renamed from: b */
        final /* synthetic */ SlidingTabLayout f24244b;

        /* renamed from: c */
        final /* synthetic */ ChatRoomActivity f24245c;

        /* renamed from: d */
        final /* synthetic */ ViewPager f24246d;

        C5974a(List<String> list, SlidingTabLayout slidingTabLayout, ChatRoomActivity chatRoomActivity, ViewPager viewPager) {
            this.f24243a = list;
            this.f24244b = slidingTabLayout;
            this.f24245c = chatRoomActivity;
            this.f24246d = viewPager;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: b */
        public void mo5002b(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: c */
        public void mo5001c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: d */
        public void mo5000d(int i) {
            TextView m13322k;
            float f;
            int size = this.f24243a.size() - 1;
            if (size >= 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    SlidingTabLayout slidingTabLayout = this.f24244b;
                    if (i == i2) {
                        m13322k = slidingTabLayout.m13322k(i2);
                        f = 16.0f;
                    } else {
                        m13322k = slidingTabLayout.m13322k(i2);
                        f = 14.0f;
                    }
                    m13322k.setTextSize(f);
                    if (i == 1) {
                        C5651b0.m7694a(this.f24245c, this.f24246d);
                    }
                    if (i3 > size) {
                        return;
                    }
                    i2 = i3;
                }
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.chat.ChatRoomActivity$b */
    /* loaded from: classes.dex */
    static final class C5975b extends AbstractC7605m implements AbstractC7567a<C7487r> {
        C5975b() {
            super(0);
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ C7487r mo851b() {
            m6825d();
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m6825d() {
            ChatRoomActivity.this.finish();
        }
    }

    /* renamed from: Q0 */
    private final void m6833Q0() {
        ReceiptDataBean data;
        ChatRoomBean room_info;
        ReceiptDataBean data2;
        Serializable serializableExtra = getIntent().getSerializableExtra("bean");
        Objects.requireNonNull(serializableExtra, "null cannot be cast to non-null type com.limit.cache.bean.chat.msg.ReceiptBean");
        ReceiptBean receiptBean = (ReceiptBean) serializableExtra;
        this.f24239u = receiptBean;
        ChatRoomBean chatRoomBean = null;
        if (receiptBean != null && (data2 = receiptBean.getData()) != null) {
            chatRoomBean = data2.getRoom_info();
        }
        this.f24240v = chatRoomBean;
        ReceiptBean receiptBean2 = this.f24239u;
        int i = 0;
        if (receiptBean2 != null && (data = receiptBean2.getData()) != null && (room_info = data.getRoom_info()) != null) {
            i = room_info.getId();
        }
        this.f24241w = i;
    }

    /* renamed from: R0 */
    private final void m6832R0() {
        C5160h.m9301q0(this).m9345O(R.color.white).m9311l0(findViewById(R.id.toolbar)).m9347M(true).m9315j0(true).m9343Q(true).m9355E();
    }

    /* renamed from: S0 */
    private final void m6831S0() {
        ((TextView) findViewById(R$id.tv_title_item_chat_room)).setVisibility(8);
        ((TextView) findViewById(R$id.tv_hint_item_chat_room)).setVisibility(8);
        ((ImageView) findViewById(R$id.iv_lock_item_chat_room)).setVisibility(8);
        C1457d.C1458a c1458a = C1457d.f6844a;
        ImageView imageView = (ImageView) findViewById(R$id.iv_bg_item_chat_room);
        ChatRoomBean chatRoomBean = this.f24240v;
        c1458a.m21744g(imageView, chatRoomBean == null ? null : chatRoomBean.getRoom_img(), 0);
    }

    /* renamed from: T0 */
    private final void m6830T0() {
        m6827W0();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("聊天");
        arrayList2.add("成员");
        ChatRoomMsgFragment.C5784a c5784a = ChatRoomMsgFragment.f23873c;
        int i = this.f24241w;
        ReceiptBean receiptBean = this.f24239u;
        ChatRoomBean chatRoomBean = this.f24240v;
        String str = null;
        arrayList.add(c5784a.m7127a(i, receiptBean, chatRoomBean == null ? null : chatRoomBean.getAdmin_id()));
        ChatRoomUserFragment.C5790a c5790a = ChatRoomUserFragment.f23886c;
        int i2 = this.f24241w;
        ReceiptBean receiptBean2 = this.f24239u;
        ChatRoomBean chatRoomBean2 = this.f24240v;
        if (chatRoomBean2 != null) {
            str = chatRoomBean2.getAdmin_id();
        }
        arrayList.add(c5790a.m7117a(i2, receiptBean2, str));
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) findViewById(R$id.mTabs);
        C7603l.m1981d(slidingTabLayout, "mTabs");
        ViewPager viewPager = (ViewPager) findViewById(R$id.viewPager);
        C7603l.m1981d(viewPager, "viewPager");
        AbstractC0557j m25370m0 = m25370m0();
        C7603l.m1981d(m25370m0, "supportFragmentManager");
        viewPager.setAdapter(new C5415u(m25370m0, arrayList, arrayList2));
        slidingTabLayout.setViewPager(viewPager);
        slidingTabLayout.m13322k(0).setTextSize(16.0f);
        viewPager.addOnPageChangeListener(new C5974a(arrayList2, slidingTabLayout, this, viewPager));
    }

    /* renamed from: U0 */
    private final void m6829U0() {
        String title;
        m6832R0();
        ChatRoomBean chatRoomBean = this.f24240v;
        String str = "聊天室";
        if (chatRoomBean != null && (title = chatRoomBean.getTitle()) != null) {
            str = title;
        }
        m15548P0(str);
        m6831S0();
        m6830T0();
    }

    /* renamed from: W0 */
    private final void m6827W0() {
        int i = R$id.tv_search_activity_chat_room;
        ((DragBtnView) findViewById(i)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.chat.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatRoomActivity.m6826X0(ChatRoomActivity.this, view);
            }
        });
        ChatRoomBean chatRoomBean = this.f24240v;
        ((DragBtnView) findViewById(i)).setVisibility(C7603l.m1984a(chatRoomBean == null ? null : chatRoomBean.getAdmin_id(), ApplicationC5437b.f23061h.m15538h().getUserId()) ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public static final void m6826X0(ChatRoomActivity chatRoomActivity, View view) {
        C7603l.m1980e(chatRoomActivity, "this$0");
        if (chatRoomActivity.f24242x == null) {
            chatRoomActivity.f24242x = new JoinRoomSearchDialog();
        }
        JoinRoomSearchDialog joinRoomSearchDialog = chatRoomActivity.f24242x;
        if (joinRoomSearchDialog == null) {
            return;
        }
        joinRoomSearchDialog.show(chatRoomActivity.m25370m0(), "sheetDialog");
    }

    @Override // android.app.Activity
    public void finish() {
        C5603h.f23433a.m7810d(this.f24241w);
        super.finish();
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onChatNoJoinRoomEvent(ChatNoJoinRoomEvent chatNoJoinRoomEvent) {
        C5672n.f23530a.m7654m(this, "提示", "由于您长时间未操作,链接中断,请重新加入聊天室", "关闭", new C5975b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_chat_room);
        m6833Q0();
        m6829U0();
        C8162c.m177c().m164p(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }
}
