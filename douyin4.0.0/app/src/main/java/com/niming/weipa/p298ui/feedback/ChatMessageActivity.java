package com.niming.weipa.p298ui.feedback;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cc.shinichi.library.ImagePreview;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.bilibili.boxing.Boxing;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing_impl.p137ui.BoxingActivity;
import com.blankj.utilcode.util.C1918ak;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.ChatMessageBean;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.feedback.p303a.ChatMessageAdapter;
import com.niming.weipa.p298ui.feedback.widget.FeedbackChatItemListener;
import com.niming.weipa.utils.L;
import com.niming.weipa.utils.OnLazyClickListener;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import top.zibin.luban.CompressionPredicate;
import top.zibin.luban.Luban;
import top.zibin.luban.OnCompressListener;

/* compiled from: ChatMessageActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 52\u00020\u00012\u00020\u0002:\u00015B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013H\u0002J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\b\u0010 \u001a\u00020\u001dH\u0002J\b\u0010!\u001a\u00020\u0005H\u0016J\u0012\u0010\"\u001a\u00020\u001d2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\"\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010)H\u0014J\u0012\u0010*\u001a\u00020\u001d2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0010\u0010-\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020,H\u0016J\b\u0010.\u001a\u00020\u001dH\u0014J\u0010\u0010/\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\u0013H\u0002J\b\u00101\u001a\u00020\u001dH\u0002J\u0012\u00102\u001a\u00020\u001d2\b\u00103\u001a\u0004\u0018\u000104H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\u0018\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, m3940d2 = {"Lcom/niming/weipa/ui/feedback/ChatMessageActivity;", "Lcom/niming/weipa/base/BaseActivity;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "REQUEST_CODE", "", "getREQUEST_CODE", "()I", "setREQUEST_CODE", "(I)V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setAbsHttpCallback", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "adapter", "Lcom/niming/weipa/ui/feedback/adapter/ChatMessageAdapter;", "avatar", "", "nick", "sendImageMsgCallBack", "getSendImageMsgCallBack", "setSendImageMsgCallBack", "sendTxtMsgCallBack", "getSendTxtMsgCallBack", "setSendTxtMsgCallBack", "to_code", "clickHeaderPhoto", "", ChatMessageBean.TYPE_IMG, "clickPhoto", "getNetData", "getViewRes", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onErrorClick", "v", "Landroid/view/View;", "onLazyClick", "onPause", "sendImageMsg", "imageUrl", "sendTxtMsg", "uploadImage", "baseMedia", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.feedback.ChatMessageActivity */
/* loaded from: classes2.dex */
public final class ChatMessageActivity extends BaseActivity implements OnLazyClickListener {

    /* renamed from: a */
    public static final C5392a f29636a = new C5392a(null);

    /* renamed from: b */
    private ChatMessageAdapter f29637b;

    /* renamed from: c */
    private String f29638c;

    /* renamed from: d */
    private String f29639d;

    /* renamed from: e */
    private String f29640e;
    @NotNull

    /* renamed from: f */
    private AbsHttpCallback f29641f = new C5393b();

    /* renamed from: g */
    private int f29642g = 100;
    @NotNull

    /* renamed from: h */
    private AbsHttpCallback f29643h = new C5399g();
    @NotNull

    /* renamed from: i */
    private AbsHttpCallback f29644i = new C5400h();

    /* renamed from: j */
    private HashMap f29645j;

    /* renamed from: b */
    public View m10771b(int i) {
        if (this.f29645j == null) {
            this.f29645j = new HashMap();
        }
        View view = (View) this.f29645j.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29645j.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: e */
    public void m10762e() {
        HashMap hashMap = this.f29645j;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_chat_message;
    }

    @Override // com.niming.weipa.utils.OnLazyClickListener, android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        OnLazyClickListener.C6567a.m6403a(this, view);
    }

    /* compiled from: ChatMessageActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/feedback/ChatMessageActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "to_code", "", "nick", "avatar", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.feedback.ChatMessageActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5392a {
        private C5392a() {
        }

        public /* synthetic */ C5392a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m10757a(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent(context, ChatMessageActivity.class);
            intent.putExtra("to_code", str);
            intent.putExtra("nick", str2);
            intent.putExtra("avatar", str3);
            context.startActivity(intent);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        this.f29638c = getIntent().getStringExtra("to_code");
        this.f29640e = getIntent().getStringExtra("avatar");
        this.f29639d = getIntent().getStringExtra("nick");
        initTitle((TitleView) m10771b(C5205R.C5207id.title_view), this.f29639d);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.activity);
        linearLayoutManager.setStackFromEnd(true);
        linearLayoutManager.setReverseLayout(false);
        RecyclerView recyclerView = (RecyclerView) m10771b(C5205R.C5207id.recycler_view);
        if (recyclerView == null) {
            Intrinsics.throwNpe();
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        this.f29637b = new ChatMessageAdapter(this.activity);
        ChatMessageAdapter aVar = this.f29637b;
        if (aVar != null) {
            aVar.m10731a(new C5395c());
        }
        RecyclerView recyclerView2 = (RecyclerView) m10771b(C5205R.C5207id.recycler_view);
        if (recyclerView2 == null) {
            Intrinsics.throwNpe();
        }
        recyclerView2.setAdapter(this.f29637b);
        XRefreshLayout xRefreshLayout = (XRefreshLayout) m10771b(C5205R.C5207id.refresh_layout);
        if (xRefreshLayout != null) {
            xRefreshLayout.mo5849b(new C5396d());
        }
        XRefreshLayout xRefreshLayout2 = (XRefreshLayout) m10771b(C5205R.C5207id.refresh_layout);
        if (xRefreshLayout2 == null) {
            Intrinsics.throwNpe();
        }
        xRefreshLayout2.mo5851b(new C5397e());
        setStatusLoading((XRefreshLayout) m10771b(C5205R.C5207id.refresh_layout));
        m10760f();
        EditText et_content = (EditText) m10771b(C5205R.C5207id.et_content);
        Intrinsics.checkExpressionValueIsNotNull(et_content, "et_content");
        et_content.setImeOptions(4);
        ((EditText) m10771b(C5205R.C5207id.et_content)).setOnEditorActionListener(new C5398f());
        ChatMessageActivity chatMessageActivity = this;
        ((ImageView) m10771b(C5205R.C5207id.iv_photo)).setOnClickListener(chatMessageActivity);
        ((TextView) m10771b(C5205R.C5207id.tv_send)).setOnClickListener(chatMessageActivity);
    }

    /* compiled from: ChatMessageActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0007\u001a\u00020\bH\n¢\u0006\u0002\b\t"}, m3940d2 = {"<anonymous>", "", "view", "Landroid/view/View;", "kotlin.jvm.PlatformType", ChatMessageBean.TYPE_IMG, "", "position", "", "click"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.feedback.ChatMessageActivity$c */
    /* loaded from: classes2.dex */
    static final class C5395c implements FeedbackChatItemListener {
        C5395c() {
        }

        @Override // com.niming.weipa.p298ui.feedback.widget.FeedbackChatItemListener
        /* renamed from: a */
        public final void mo10696a(View view, String str, int i) {
            if (TextUtils.isEmpty(str)) {
                ToastUtils.m30052a("图片不存在呢", new Object[0]);
            } else {
                ImagePreview.m34297a().m34293a(ChatMessageActivity.this.activity).m34296a(0).m34287a(str).m34274d(true).m34285a(false).m34275d(CropImageView.f35066b).m34249x();
            }
        }
    }

    /* compiled from: ChatMessageActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.feedback.ChatMessageActivity$d */
    /* loaded from: classes2.dex */
    static final class C5396d implements OnRefreshListener {
        C5396d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ChatMessageActivity.this.currentPage++;
            ChatMessageActivity.this.m10760f();
        }
    }

    /* compiled from: ChatMessageActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.feedback.ChatMessageActivity$e */
    /* loaded from: classes2.dex */
    static final class C5397e implements AbstractC6691b {
        C5397e() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ChatMessageActivity.this.currentPage = 1;
            ChatMessageActivity.this.m10760f();
        }
    }

    /* compiled from: ChatMessageActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, m3940d2 = {"com/niming/weipa/ui/feedback/ChatMessageActivity$initView$4", "Landroid/widget/TextView$OnEditorActionListener;", "onEditorAction", "", "v", "Landroid/widget/TextView;", "actionId", "", NotificationCompat.f4165ai, "Landroid/view/KeyEvent;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.feedback.ChatMessageActivity$f */
    /* loaded from: classes2.dex */
    public static final class C5398f implements TextView.OnEditorActionListener {
        C5398f() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(@Nullable TextView textView, int i, @Nullable KeyEvent keyEvent) {
            if (i != 4) {
                return false;
            }
            ChatMessageActivity.this.m10758h();
            return true;
        }
    }

    @Override // com.niming.framework.base.BaseActivity, com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener
    public void onErrorClick(@Nullable View view) {
        this.currentPage = 1;
        setStatusLoading((XRefreshLayout) m10771b(C5205R.C5207id.refresh_layout));
        m10760f();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        KeyboardUtils.m30787b((EditText) m10771b(C5205R.C5207id.et_content));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public final void m10760f() {
        HttpHelper2.m11293a().m11197h(this.f29638c, this.currentPage, this.f29641f);
    }

    /* compiled from: ChatMessageActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/feedback/ChatMessageActivity$absHttpCallback$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.feedback.ChatMessageActivity$b */
    /* loaded from: classes2.dex */
    public static final class C5393b extends AbsHttpCallback {
        C5393b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            List<ChatMessageBean> data;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List data2 = JSONUtil.m12168b(result.getData(), ChatMessageBean.class);
                XRefreshLayout xRefreshLayout = (XRefreshLayout) ChatMessageActivity.this.m10771b(C5205R.C5207id.refresh_layout);
                if (xRefreshLayout == null) {
                    Intrinsics.throwNpe();
                }
                xRefreshLayout.mo5864O(data2.size() == 20);
                if (ChatMessageActivity.this.currentPage == 1) {
                    ChatMessageAdapter aVar = ChatMessageActivity.this.f29637b;
                    if (aVar != null) {
                        aVar.replaceAll(data2);
                    }
                    ((RecyclerView) ChatMessageActivity.this.m10771b(C5205R.C5207id.recycler_view)).postDelayed(new RunnableC5394a(), 100L);
                } else {
                    ChatMessageAdapter aVar2 = ChatMessageActivity.this.f29637b;
                    if (!(aVar2 == null || (data = aVar2.getData()) == null)) {
                        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                        data.addAll(0, data2);
                    }
                    ChatMessageAdapter aVar3 = ChatMessageActivity.this.f29637b;
                    if (aVar3 != null) {
                        aVar3.notifyItemRangeInserted(0, data2.size());
                    }
                    if (ObjectUtils.m30709a((Collection) data2)) {
                        ChatMessageActivity chatMessageActivity = ChatMessageActivity.this;
                        chatMessageActivity.currentPage--;
                    }
                }
                ChatMessageActivity.this.setStatusComplete();
            } else if (ChatMessageActivity.this.currentPage == 1) {
                ChatMessageActivity.this.setStatusNetworkError();
            } else {
                ChatMessageActivity.this.setStatusComplete();
            }
        }

        /* compiled from: ChatMessageActivity.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3940d2 = {"<anonymous>", "", "run"}, m3939k = 3, m3938mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.ui.feedback.ChatMessageActivity$b$a */
        /* loaded from: classes2.dex */
        static final class RunnableC5394a implements Runnable {
            RunnableC5394a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                Object[] objArr = new Object[1];
                StringBuilder sb = new StringBuilder();
                sb.append("adapter?.count = ");
                ChatMessageAdapter aVar = ChatMessageActivity.this.f29637b;
                sb.append(aVar != null ? Integer.valueOf(aVar.getCount()) : null);
                objArr[0] = sb.toString();
                LogUtils.m31413b(objArr);
                ChatMessageAdapter aVar2 = ChatMessageActivity.this.f29637b;
                if (aVar2 != null) {
                    ((RecyclerView) ChatMessageActivity.this.m10771b(C5205R.C5207id.recycler_view)).scrollToPosition(aVar2.getCount() - 1);
                }
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) ChatMessageActivity.this.m10771b(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5826q();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) ChatMessageActivity.this.m10771b(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.mo5828p();
            }
        }
    }

    @NotNull
    /* renamed from: a */
    public final AbsHttpCallback m10782a() {
        return this.f29641f;
    }

    /* renamed from: a */
    public final void m10779a(@NotNull AbsHttpCallback aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f29641f = aVar;
    }

    /* renamed from: a */
    private final void m10773a(String str) {
        ImagePreview.m34297a().m34293a(this.activity).m34296a(0).m34287a(str).m34274d(true).m34285a(false).m34275d(CropImageView.f35066b).m34249x();
    }

    /* renamed from: a */
    public final void m10781a(int i) {
        this.f29642g = i;
    }

    /* renamed from: b */
    public final int m10772b() {
        return this.f29642g;
    }

    /* renamed from: g */
    private final void m10759g() {
        BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.SINGLE_IMG);
        boxingConfig.m31831f(R.drawable.icon_img_placeholder).m31825i(R.drawable.icon_img_placeholder);
        Boxing.m31905a(boxingConfig).m31914a(this.activity, BoxingActivity.class).m31918a(this.activity, this.f29642g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == this.f29642g) {
            ArrayList<BaseMedia> a = Boxing.m31910a(intent);
            if (!ObjectUtils.m30709a((Collection) a)) {
                if (a == null) {
                    Intrinsics.throwNpe();
                }
                m10780a(a.get(0));
            }
        }
    }

    /* renamed from: a */
    private final void m10780a(BaseMedia baseMedia) {
        showDialog("上传图片中");
        String str = C1918ak.m30650w() + File.separator + "compress";
        FileUtils.m28815e(str);
        Luban.C7633a a = Luban.m480a(this);
        if (baseMedia == null) {
            Intrinsics.throwNpe();
        }
        a.m462a(baseMedia.getPath()).m453b(100).m452b(str).m460a(C5401i.f29654a).m457a(new C5402j()).m466a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatMessageActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", FileDownloadModel.f27543e, "", "kotlin.jvm.PlatformType", "apply"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.feedback.ChatMessageActivity$i */
    /* loaded from: classes2.dex */
    public static final class C5401i implements CompressionPredicate {

        /* renamed from: a */
        public static final C5401i f29654a = new C5401i();

        C5401i() {
        }

        @Override // top.zibin.luban.CompressionPredicate
        /* renamed from: a */
        public final boolean mo484a(String path) {
            if (TextUtils.isEmpty(path)) {
                return false;
            }
            Intrinsics.checkExpressionValueIsNotNull(path, "path");
            if (path != null) {
                String lowerCase = path.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                return !StringsKt.endsWith$default(lowerCase, ".gif", false, 2, (Object) null);
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
    }

    /* compiled from: ChatMessageActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m3940d2 = {"com/niming/weipa/ui/feedback/ChatMessageActivity$uploadImage$2", "Ltop/zibin/luban/OnCompressListener;", "onError", "", "e", "", "onStart", "onSuccess", "file", "Ljava/io/File;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.feedback.ChatMessageActivity$j */
    /* loaded from: classes2.dex */
    public static final class C5402j implements OnCompressListener {
        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo441a() {
        }

        C5402j() {
        }

        /* compiled from: ChatMessageActivity.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/feedback/ChatMessageActivity$uploadImage$2$onSuccess$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.ui.feedback.ChatMessageActivity$j$a */
        /* loaded from: classes2.dex */
        public static final class C5403a extends AbsHttpCallback {
            C5403a() {
            }

            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(@NotNull Result result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                if (result.isOk()) {
                    String file_path = result.getResultStr("file_path");
                    ChatMessageActivity chatMessageActivity = ChatMessageActivity.this;
                    Intrinsics.checkExpressionValueIsNotNull(file_path, "file_path");
                    chatMessageActivity.m10768b(file_path);
                    return;
                }
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
                ChatMessageActivity.this.dismissDialog();
            }
        }

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo440a(@NotNull File file) {
            Intrinsics.checkParameterIsNotNull(file, "file");
            HttpHelper2.m11293a().m11275a(file, "chatImage", (AbsHttpCallback) new C5403a());
        }

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo439a(@NotNull Throwable e) {
            Intrinsics.checkParameterIsNotNull(e, "e");
            L.m6439a("niming", "===压缩失败" + e.getLocalizedMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m10768b(String str) {
        if (!TextUtils.isEmpty(str)) {
            showDialog("发送消息中");
            HttpHelper2.m11293a().m11223d(this.f29638c, ChatMessageBean.TYPE_IMG, str, this.f29643h);
        }
    }

    /* compiled from: ChatMessageActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/feedback/ChatMessageActivity$sendImageMsgCallBack$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.feedback.ChatMessageActivity$g */
    /* loaded from: classes2.dex */
    public static final class C5399g extends AbsHttpCallback {
        C5399g() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ChatMessageActivity.this.currentPage = 1;
                ChatMessageActivity.this.m10760f();
                RecyclerView recyclerView = (RecyclerView) ChatMessageActivity.this.m10771b(C5205R.C5207id.recycler_view);
                if (recyclerView == null) {
                    Intrinsics.throwNpe();
                }
                ChatMessageAdapter aVar = ChatMessageActivity.this.f29637b;
                if (aVar == null) {
                    Intrinsics.throwNpe();
                }
                recyclerView.scrollToPosition(aVar.getItemCount() - 1);
            }
            ChatMessageActivity.this.dismissDialog();
        }
    }

    /* renamed from: b */
    public final void m10770b(@NotNull AbsHttpCallback aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f29643h = aVar;
    }

    @NotNull
    /* renamed from: c */
    public final AbsHttpCallback m10767c() {
        return this.f29643h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public final void m10758h() {
        EditText editText = (EditText) m10771b(C5205R.C5207id.et_content);
        if (editText == null) {
            Intrinsics.throwNpe();
        }
        String obj = editText.getText().toString();
        KeyboardUtils.m30793a((EditText) m10771b(C5205R.C5207id.et_content));
        if (!TextUtils.isEmpty(obj)) {
            HttpHelper2.m11293a().m11223d(this.f29638c, "text", obj, this.f29644i);
        }
    }

    /* compiled from: ChatMessageActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/feedback/ChatMessageActivity$sendTxtMsgCallBack$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.feedback.ChatMessageActivity$h */
    /* loaded from: classes2.dex */
    public static final class C5400h extends AbsHttpCallback {
        C5400h() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ChatMessageActivity.this.currentPage = 1;
                ChatMessageActivity.this.m10760f();
                RecyclerView recyclerView = (RecyclerView) ChatMessageActivity.this.m10771b(C5205R.C5207id.recycler_view);
                if (recyclerView == null) {
                    Intrinsics.throwNpe();
                }
                ChatMessageAdapter aVar = ChatMessageActivity.this.f29637b;
                if (aVar == null) {
                    Intrinsics.throwNpe();
                }
                recyclerView.scrollToPosition(aVar.getItemCount() - 1);
                EditText editText = (EditText) ChatMessageActivity.this.m10771b(C5205R.C5207id.et_content);
                if (editText == null) {
                    Intrinsics.throwNpe();
                }
                editText.setText("");
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: c */
    public final void m10766c(@NotNull AbsHttpCallback aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f29644i = aVar;
    }

    @NotNull
    /* renamed from: d */
    public final AbsHttpCallback m10764d() {
        return this.f29644i;
    }

    @Override // com.niming.weipa.utils.OnLazyClickListener
    public void onLazyClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        int id = v.getId();
        if (id == R.id.iv_photo) {
            m10759g();
        } else if (id == R.id.tv_send) {
            m10758h();
        }
    }
}
