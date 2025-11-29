package com.niming.weipa.ui.feedback;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cc.shinichi.library.ImagePreview;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing_impl.ui.BoxingActivity;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.k0;
import com.blankj.utilcode.util.l0;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.ChatMessageBean;
import com.niming.weipa.utils.u;
import com.niming.weipa.utils.x;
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
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import top.zibin.luban.f;

/* compiled from: ChatMessageActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0001;B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013H\u0002J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u001dH\u0002J\b\u0010%\u001a\u00020\u0005H\u0016J\u0010\u0010&\u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J\u0012\u0010'\u001a\u00020\u001d2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0018\u0010*\u001a\u00020!2\b\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010\"\u001a\u00020#J\"\u0010-\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u000101H\u0014J\u0012\u00102\u001a\u00020\u001d2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0010\u00103\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020,H\u0016J\b\u00104\u001a\u00020\u001dH\u0014J\u0010\u00105\u001a\u00020\u001d2\u0006\u00106\u001a\u00020\u0013H\u0002J\b\u00107\u001a\u00020\u001dH\u0002J\u0012\u00108\u001a\u00020\u001d2\b\u00109\u001a\u0004\u0018\u00010:H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\u0018\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/niming/weipa/ui/feedback/ChatMessageActivity;", "Lcom/niming/weipa/base/BaseActivity;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "REQUEST_CODE", "", "getREQUEST_CODE", "()I", "setREQUEST_CODE", "(I)V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setAbsHttpCallback", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "adapter", "Lcom/niming/weipa/ui/feedback/adapter/ChatMessageAdapter;", "avatar", "", "nick", "sendImageMsgCallBack", "getSendImageMsgCallBack", "setSendImageMsgCallBack", "sendTxtMsgCallBack", "getSendTxtMsgCallBack", "setSendTxtMsgCallBack", "to_code", "clickHeaderPhoto", "", ChatMessageBean.TYPE_IMG, "clickPhoto", "dispatchTouchEvent", "", NotificationCompat.i0, "Landroid/view/MotionEvent;", "getNetData", "getViewRes", "handlerOtherTypeDispatchTouchEvent", "initView", "savedInstanceState", "Landroid/os/Bundle;", "isShouldHideInput", "v", "Landroid/view/View;", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onErrorClick", "onLazyClick", "onPause", "sendImageMsg", "imageUrl", "sendTxtMsg", "uploadImage", "baseMedia", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class ChatMessageActivity extends BaseActivity implements x {
    public static final a x0 = new a(null);
    private com.niming.weipa.ui.feedback.a.a o0;
    private String p0;
    private String q0;
    private String r0;
    @NotNull
    private com.niming.weipa.e.a s0 = new b();
    private int t0 = 100;
    @NotNull
    private com.niming.weipa.e.a u0 = new g();
    @NotNull
    private com.niming.weipa.e.a v0 = new h();
    private HashMap w0;

    /* compiled from: ChatMessageActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final void a(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent(context, ChatMessageActivity.class);
            intent.putExtra("to_code", str);
            intent.putExtra("nick", str2);
            intent.putExtra("avatar", str3);
            context.startActivity(intent);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: ChatMessageActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, d2 = {"com/niming/weipa/ui/feedback/ChatMessageActivity$absHttpCallback$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", com.alipay.sdk.util.j.f3202c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {

        /* compiled from: ChatMessageActivity.kt */
        /* loaded from: classes2.dex */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                Object[] objArr = new Object[1];
                StringBuilder sb = new StringBuilder();
                sb.append("adapter?.count = ");
                com.niming.weipa.ui.feedback.a.a aVar = ChatMessageActivity.this.o0;
                sb.append(aVar != null ? Integer.valueOf(aVar.getCount()) : null);
                objArr[0] = sb.toString();
                LogUtils.b(objArr);
                com.niming.weipa.ui.feedback.a.a aVar2 = ChatMessageActivity.this.o0;
                if (aVar2 != null) {
                    ((RecyclerView) ChatMessageActivity.this.a(R.id.recycler_view)).scrollToPosition(aVar2.getCount() - 1);
                }
            }
        }

        b() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) ChatMessageActivity.this.a(R.id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) ChatMessageActivity.this.a(R.id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.b();
            }
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            List<ChatMessageBean> data;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List data2 = com.niming.framework.b.g.a(result.getData(), ChatMessageBean.class);
                XRefreshLayout xRefreshLayout = (XRefreshLayout) ChatMessageActivity.this.a(R.id.refresh_layout);
                if (xRefreshLayout == null) {
                    Intrinsics.throwNpe();
                }
                xRefreshLayout.h(data2.size() == 20);
                if (((BaseActivity) ChatMessageActivity.this).currentPage == 1) {
                    com.niming.weipa.ui.feedback.a.a aVar = ChatMessageActivity.this.o0;
                    if (aVar != null) {
                        aVar.replaceAll(data2);
                    }
                    ((RecyclerView) ChatMessageActivity.this.a(R.id.recycler_view)).postDelayed(new a(), 100L);
                } else {
                    com.niming.weipa.ui.feedback.a.a aVar2 = ChatMessageActivity.this.o0;
                    if (!(aVar2 == null || (data = aVar2.getData()) == null)) {
                        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                        data.addAll(0, data2);
                    }
                    com.niming.weipa.ui.feedback.a.a aVar3 = ChatMessageActivity.this.o0;
                    if (aVar3 != null) {
                        aVar3.notifyItemRangeInserted(0, data2.size());
                    }
                    if (k0.a((Collection) data2)) {
                        ChatMessageActivity chatMessageActivity = ChatMessageActivity.this;
                        ((BaseActivity) chatMessageActivity).currentPage--;
                    }
                }
                ChatMessageActivity.this.setStatusComplete();
            } else if (((BaseActivity) ChatMessageActivity.this).currentPage == 1) {
                ChatMessageActivity.this.setStatusNetworkError();
            } else {
                ChatMessageActivity.this.setStatusComplete();
            }
        }
    }

    /* compiled from: ChatMessageActivity.kt */
    /* loaded from: classes2.dex */
    static final class c implements com.niming.weipa.ui.feedback.widget.a {
        c() {
        }

        @Override // com.niming.weipa.ui.feedback.widget.a
        public final void a(View view, String str, int i) {
            if (TextUtils.isEmpty(str)) {
                ToastUtils.c("图片不存在呢", new Object[0]);
            } else {
                ImagePreview.x().a(((com.niming.framework.base.BaseActivity) ChatMessageActivity.this).activity).e(0).b(str).b(true).d(false).g(CropImageView.U0).w();
            }
        }
    }

    /* compiled from: ChatMessageActivity.kt */
    /* loaded from: classes2.dex */
    static final class d implements com.scwang.smartrefresh.layout.c.d {
        d() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) ChatMessageActivity.this).currentPage++;
            ChatMessageActivity.this.j();
        }
    }

    /* compiled from: ChatMessageActivity.kt */
    /* loaded from: classes2.dex */
    static final class e implements com.scwang.smartrefresh.layout.c.b {
        e() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) ChatMessageActivity.this).currentPage = 1;
            ChatMessageActivity.this.j();
        }
    }

    /* compiled from: ChatMessageActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f implements TextView.OnEditorActionListener {
        f() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(@Nullable TextView textView, int i, @Nullable KeyEvent keyEvent) {
            if (i != 4) {
                return false;
            }
            ChatMessageActivity.this.k();
            return true;
        }
    }

    /* compiled from: ChatMessageActivity.kt */
    /* loaded from: classes2.dex */
    public static final class g extends com.niming.weipa.e.a {
        g() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ((BaseActivity) ChatMessageActivity.this).currentPage = 1;
                ChatMessageActivity.this.j();
                RecyclerView recyclerView = (RecyclerView) ChatMessageActivity.this.a(R.id.recycler_view);
                if (recyclerView == null) {
                    Intrinsics.throwNpe();
                }
                com.niming.weipa.ui.feedback.a.a aVar = ChatMessageActivity.this.o0;
                if (aVar == null) {
                    Intrinsics.throwNpe();
                }
                recyclerView.scrollToPosition(aVar.getItemCount() - 1);
            }
            ChatMessageActivity.this.dismissDialog();
        }
    }

    /* compiled from: ChatMessageActivity.kt */
    /* loaded from: classes2.dex */
    public static final class h extends com.niming.weipa.e.a {
        h() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ((BaseActivity) ChatMessageActivity.this).currentPage = 1;
                ChatMessageActivity.this.j();
                RecyclerView recyclerView = (RecyclerView) ChatMessageActivity.this.a(R.id.recycler_view);
                if (recyclerView == null) {
                    Intrinsics.throwNpe();
                }
                com.niming.weipa.ui.feedback.a.a aVar = ChatMessageActivity.this.o0;
                if (aVar == null) {
                    Intrinsics.throwNpe();
                }
                recyclerView.scrollToPosition(aVar.getItemCount() - 1);
                EditText editText = (EditText) ChatMessageActivity.this.a(R.id.et_content);
                if (editText == null) {
                    Intrinsics.throwNpe();
                }
                editText.setText("");
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatMessageActivity.kt */
    /* loaded from: classes2.dex */
    public static final class i implements top.zibin.luban.c {

        /* renamed from: a  reason: collision with root package name */
        public static final i f8517a = new i();

        i() {
        }

        @Override // top.zibin.luban.c
        public final boolean a(String path) {
            boolean endsWith$default;
            if (TextUtils.isEmpty(path)) {
                return false;
            }
            Intrinsics.checkExpressionValueIsNotNull(path, "path");
            if (path != null) {
                String lowerCase = path.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                endsWith$default = StringsKt__StringsJVMKt.endsWith$default(lowerCase, ".gif", false, 2, null);
                return !endsWith$default;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
    }

    /* compiled from: ChatMessageActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/niming/weipa/ui/feedback/ChatMessageActivity$uploadImage$2", "Ltop/zibin/luban/OnCompressListener;", "onError", "", "e", "", "onStart", "onSuccess", "file", "Ljava/io/File;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public static final class j implements top.zibin.luban.g {

        /* compiled from: ChatMessageActivity.kt */
        /* loaded from: classes2.dex */
        public static final class a extends com.niming.weipa.e.a {
            a() {
            }

            @Override // com.niming.weipa.e.a
            protected void onSuccess(@NotNull Result result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                if (result.isOk()) {
                    String file_path = result.getResultStr("file_path");
                    ChatMessageActivity chatMessageActivity = ChatMessageActivity.this;
                    Intrinsics.checkExpressionValueIsNotNull(file_path, "file_path");
                    chatMessageActivity.c(file_path);
                    return;
                }
                ToastUtils.c(result.getMessage(), new Object[0]);
                ChatMessageActivity.this.dismissDialog();
            }
        }

        j() {
        }

        @Override // top.zibin.luban.g
        public void a(@NotNull File file) {
            Intrinsics.checkParameterIsNotNull(file, "file");
            com.niming.weipa.e.c.b().a(file, "chatImage", (com.niming.weipa.e.a) new a());
        }

        @Override // top.zibin.luban.g
        public void onStart() {
        }

        @Override // top.zibin.luban.g
        public void a(@NotNull Throwable e) {
            Intrinsics.checkParameterIsNotNull(e, "e");
            u.a("niming", "===压缩失败" + e.getLocalizedMessage());
        }
    }

    private final void i() {
        BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.SINGLE_IMG);
        boxingConfig.f(com.wechat.zeroone_twenty_five_0125.R.drawable.icon_img_placeholder).c(com.wechat.zeroone_twenty_five_0125.R.drawable.icon_img_placeholder);
        com.bilibili.boxing.b.a(boxingConfig).a(this.activity, BoxingActivity.class).a(this.activity, this.t0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        com.niming.weipa.e.c.b().a(this.p0, ((BaseActivity) this).currentPage, this.s0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        EditText editText = (EditText) a(R.id.et_content);
        if (editText == null) {
            Intrinsics.throwNpe();
        }
        String obj = editText.getText().toString();
        KeyboardUtils.b((EditText) a(R.id.et_content));
        if (!TextUtils.isEmpty(obj)) {
            com.niming.weipa.e.c.b().c(this.p0, "text", obj, this.v0);
        }
    }

    public View a(int i2) {
        if (this.w0 == null) {
            this.w0 = new HashMap();
        }
        View view = (View) this.w0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.w0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.w0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        int[] iArr = {0, 0};
        ((TextView) a(R.id.tv_send)).getLocationInWindow(iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        int height = ((TextView) a(R.id.tv_send)).getHeight() + i3;
        int width = ((TextView) a(R.id.tv_send)).getWidth() + i2;
        int x = (int) event.getX();
        int y = (int) event.getY();
        if (x <= i2 || x >= width || y <= i3 || y >= height) {
            a(event);
            return false;
        } else if (getWindow().superDispatchTouchEvent(event)) {
            return true;
        } else {
            return onTouchEvent(event);
        }
    }

    @NotNull
    public final com.niming.weipa.e.a g() {
        return this.u0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_chat_message;
    }

    @NotNull
    public final com.niming.weipa.e.a h() {
        return this.v0;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        this.p0 = getIntent().getStringExtra("to_code");
        this.r0 = getIntent().getStringExtra("avatar");
        this.q0 = getIntent().getStringExtra("nick");
        initTitle((TitleView) a(R.id.title_view), this.q0);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.activity);
        linearLayoutManager.setStackFromEnd(true);
        linearLayoutManager.setReverseLayout(false);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recycler_view);
        if (recyclerView == null) {
            Intrinsics.throwNpe();
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        this.o0 = new com.niming.weipa.ui.feedback.a.a(this.activity);
        com.niming.weipa.ui.feedback.a.a aVar = this.o0;
        if (aVar != null) {
            aVar.a(new c());
        }
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recycler_view);
        if (recyclerView2 == null) {
            Intrinsics.throwNpe();
        }
        recyclerView2.setAdapter(this.o0);
        XRefreshLayout xRefreshLayout = (XRefreshLayout) a(R.id.refresh_layout);
        if (xRefreshLayout != null) {
            xRefreshLayout.a((com.scwang.smartrefresh.layout.c.d) new d());
        }
        XRefreshLayout xRefreshLayout2 = (XRefreshLayout) a(R.id.refresh_layout);
        if (xRefreshLayout2 == null) {
            Intrinsics.throwNpe();
        }
        xRefreshLayout2.a((com.scwang.smartrefresh.layout.c.b) new e());
        setStatusLoading((XRefreshLayout) a(R.id.refresh_layout));
        j();
        EditText et_content = (EditText) a(R.id.et_content);
        Intrinsics.checkExpressionValueIsNotNull(et_content, "et_content");
        et_content.setImeOptions(4);
        ((EditText) a(R.id.et_content)).setOnEditorActionListener(new f());
        ((ImageView) a(R.id.iv_photo)).setOnClickListener(this);
        ((TextView) a(R.id.tv_send)).setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == this.t0) {
            ArrayList<BaseMedia> a2 = com.bilibili.boxing.b.a(intent);
            if (!k0.a((Collection) a2)) {
                if (a2 == null) {
                    Intrinsics.throwNpe();
                }
                a(a2.get(0));
            }
        }
    }

    @Override // com.niming.weipa.utils.x, android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        x.a.a(this, view);
    }

    @Override // com.niming.framework.base.BaseActivity, com.smartcity.commonbase.widget.pagestatus.f
    public void onErrorClick(@Nullable View view) {
        ((BaseActivity) this).currentPage = 1;
        setStatusLoading((XRefreshLayout) a(R.id.refresh_layout));
        j();
    }

    @Override // com.niming.weipa.utils.x
    public void onLazyClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        int id = v.getId();
        if (id == com.wechat.zeroone_twenty_five_0125.R.id.iv_photo) {
            i();
        } else if (id == com.wechat.zeroone_twenty_five_0125.R.id.tv_send) {
            k();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        KeyboardUtils.a((EditText) a(R.id.et_content));
    }

    private final void b(String str) {
        ImagePreview.x().a(this.activity).e(0).b(str).b(true).d(false).g(CropImageView.U0).w();
    }

    @NotNull
    public final com.niming.weipa.e.a c() {
        return this.s0;
    }

    public final int d() {
        return this.t0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            showDialog("发送消息中");
            com.niming.weipa.e.c.b().c(this.p0, ChatMessageBean.TYPE_IMG, str, this.u0);
        }
    }

    public final void a(@NotNull com.niming.weipa.e.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.s0 = aVar;
    }

    public final void c(@NotNull com.niming.weipa.e.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.v0 = aVar;
    }

    private final void a(BaseMedia baseMedia) {
        showDialog("上传图片中");
        String str = l0.g() + File.separator + "compress";
        a0.b(str);
        f.b d2 = top.zibin.luban.f.d(this);
        if (baseMedia == null) {
            Intrinsics.throwNpe();
        }
        d2.b(baseMedia.getPath()).a(100).c(str).a(i.f8517a).a(new j()).b();
    }

    public final void b(int i2) {
        this.t0 = i2;
    }

    public final void b(@NotNull com.niming.weipa.e.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.u0 = aVar;
    }

    private final boolean a(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (a(currentFocus, motionEvent)) {
                Object systemService = getSystemService("input_method");
                if (systemService != null) {
                    InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                    if (inputMethodManager != null) {
                        if (currentFocus == null) {
                            Intrinsics.throwNpe();
                        }
                        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        } else if (getWindow().superDispatchTouchEvent(motionEvent)) {
            return true;
        } else {
            return onTouchEvent(motionEvent);
        }
    }

    public final boolean a(@Nullable View view, @NotNull MotionEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (view == null || !(view instanceof EditText)) {
            return false;
        }
        int[] iArr = {0, 0};
        view.getLocationInWindow(iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        int height = view.getHeight() + i3;
        int width = view.getWidth() + i2;
        if (event.getX() > i2 && event.getX() < width && event.getY() > i3 && event.getY() < height) {
            return false;
        }
        view.setFocusable(false);
        view.setFocusableInTouchMode(true);
        return true;
    }
}
