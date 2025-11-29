package com.niming.weipa.ui.record_video;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.NetworkType;
import androidx.work.b;
import androidx.work.d;
import androidx.work.k;
import androidx.work.q;
import androidx.work.s;
import com.blankj.utilcode.constant.TimeConstants;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.k0;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.monter.changeavaterview.e;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.PostWorkEvent;
import com.niming.weipa.model.SelectedCoverModel;
import com.niming.weipa.ui.record_video.a.c;
import com.niming.weipa.ui.record_video.activity.PostVideoActivity;
import com.niming.weipa.utils.y;
import com.niming.weipa.work.DeleteCoverCacheWork;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.io.FilenameFilter;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SelectVideoCoverActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 !2\u00020\u0001:\u0001!B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0006H\u0002J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\u0012\u0010\u0014\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\u0018\u001a\u00020\u0010H\u0016J\b\u0010\u0019\u001a\u00020\u0010H\u0016J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\b\u0010\u001d\u001a\u00020\u0010H\u0002J\"\u0010\u001e\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\fH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/niming/weipa/ui/record_video/SelectVideoCoverActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/record_video/adapter/SelectCoverAdapter;", "currentBitmap", "", "diamond_limit", "", "duration", "", "isFromPostVideo", "", "is_long", "videoPath", "deleteFileCache", "", "imageCacheParent", "getViewRes", "init", "initView", "savedInstanceState", "Landroid/os/Bundle;", "nextStep", "onBackPressed", "onDestroy", "onMessageEvent", NotificationCompat.i0, "Lcom/niming/weipa/model/PostWorkEvent;", "showSelectTopBgDialog", "startClearCacheWork", "filterImageUrl", "deleteAll", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class SelectVideoCoverActivity extends BaseActivity {
    public static final int w0 = 949;
    public static final int x0 = 943;
    public static final a y0 = new a(null);
    private String o0;
    private com.niming.weipa.ui.record_video.a.c p0;
    private long q0;
    private boolean r0;
    private String s0 = "0";
    private int t0 = tv.danmaku.ijk.media.player.h.i;
    private String u0;
    private HashMap v0;

    /* compiled from: SelectVideoCoverActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Context context, @Nullable String str, @NotNull String is_long, int i, boolean z) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(is_long, "is_long");
            Intent intent = new Intent(context, SelectVideoCoverActivity.class);
            intent.putExtra("videoPath", str);
            intent.putExtra("isFromPostVideo", z);
            intent.putExtra("is_long", is_long);
            intent.putExtra("diamond_limit", i);
            context.startActivity(intent);
        }
    }

    /* compiled from: SelectVideoCoverActivity.kt */
    /* loaded from: classes2.dex */
    static final class b implements FilenameFilter {

        /* renamed from: a  reason: collision with root package name */
        public static final b f9091a = new b();

        b() {
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return (Intrinsics.areEqual("clip.mp4", str) ^ true) && (Intrinsics.areEqual("compress", str) ^ true);
        }
    }

    /* compiled from: SelectVideoCoverActivity.kt */
    /* loaded from: classes2.dex */
    static final class c extends Lambda implements Function1<TextView, Unit> {
        c() {
            super(1);
        }

        public final void a(TextView textView) {
            SelectVideoCoverActivity.this.c();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SelectVideoCoverActivity.kt */
    /* loaded from: classes2.dex */
    static final class d extends Lambda implements Function1<ImageView, Unit> {
        d() {
            super(1);
        }

        public final void a(ImageView imageView) {
            SelectVideoCoverActivity.this.onBackPressed();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SelectVideoCoverActivity.kt */
    /* loaded from: classes2.dex */
    static final class e extends Lambda implements Function1<TextView, Unit> {
        e() {
            super(1);
        }

        public final void a(TextView textView) {
            SelectVideoCoverActivity selectVideoCoverActivity = SelectVideoCoverActivity.this;
            selectVideoCoverActivity.c(selectVideoCoverActivity.u0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SelectVideoCoverActivity.kt */
    /* loaded from: classes2.dex */
    static final class f implements c.b {
        f() {
        }

        @Override // com.niming.weipa.ui.record_video.a.c.b
        public final void a(String str) {
            SelectVideoCoverActivity.this.u0 = str;
            com.niming.weipa.c.a.i(((com.niming.framework.base.BaseActivity) SelectVideoCoverActivity.this).activity, SelectVideoCoverActivity.this.u0, (ImageView) SelectVideoCoverActivity.this.a(R.id.iv_current_image));
        }
    }

    /* compiled from: SelectVideoCoverActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    static final class g implements Runnable {
        final /* synthetic */ String p0;
        final /* synthetic */ String q0;

        /* compiled from: SelectVideoCoverActivity.kt */
        /* loaded from: classes2.dex */
        static final class a implements Runnable {
            final /* synthetic */ String p0;
            final /* synthetic */ int q0;

            a(String str, int i) {
                this.p0 = str;
                this.q0 = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                SelectedCoverModel selectedCoverModel = new SelectedCoverModel();
                selectedCoverModel.setPath(this.p0);
                selectedCoverModel.setSelected(this.q0 == 0);
                com.niming.weipa.ui.record_video.a.c cVar = SelectVideoCoverActivity.this.p0;
                if (cVar == null) {
                    Intrinsics.throwNpe();
                }
                cVar.add(this.q0, selectedCoverModel);
            }
        }

        g(String str, String str2) {
            this.p0 = str;
            this.q0 = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    Uri.fromFile(new File(SelectVideoCoverActivity.this.o0));
                    mediaMetadataRetriever.setDataSource(SelectVideoCoverActivity.this.o0);
                    SelectVideoCoverActivity selectVideoCoverActivity = SelectVideoCoverActivity.this;
                    String extractMetadata = mediaMetadataRetriever.extractMetadata(9);
                    Intrinsics.checkExpressionValueIsNotNull(extractMetadata, "mMMR.extractMetadata(Med…er.METADATA_KEY_DURATION)");
                    selectVideoCoverActivity.q0 = Long.parseLong(extractMetadata);
                    long j = 3000;
                    if (SelectVideoCoverActivity.this.q0 <= 20000) {
                        j = 1000;
                    } else if (SelectVideoCoverActivity.this.q0 > ((long) TimeConstants.f3443c)) {
                        j = DefaultRenderersFactory.e;
                    }
                    int ceil = (int) Math.ceil((((float) SelectVideoCoverActivity.this.q0) * 1.0f) / ((float) j));
                    long j2 = 0;
                    for (int i = 0; i < ceil; i++) {
                        if (j2 > SelectVideoCoverActivity.this.q0) {
                            j2 = SelectVideoCoverActivity.this.q0;
                        }
                        Log.d(((BaseActivity) SelectVideoCoverActivity.this).TAG, "getThumbnail()  [$i] time:$millSec");
                        Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(TimeUnit.MICROSECONDS.convert(j2, TimeUnit.MILLISECONDS));
                        Activity activity = ((com.niming.framework.base.BaseActivity) SelectVideoCoverActivity.this).activity;
                        String str = this.p0;
                        String a2 = y.a(activity, str, this.q0 + "_" + i);
                        com.niming.weipa.utils.f.b(((com.niming.framework.base.BaseActivity) SelectVideoCoverActivity.this).activity, a2, frameAtTime);
                        SelectVideoCoverActivity.this.runOnUiThread(new a(a2, i));
                        j2 += j;
                    }
                } catch (Exception e) {
                    LogUtils.c(" Exception  " + e.getMessage());
                }
            } finally {
                mediaMetadataRetriever.release();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SelectVideoCoverActivity.kt */
    /* loaded from: classes2.dex */
    public static final class h implements top.zibin.luban.c {

        /* renamed from: a  reason: collision with root package name */
        public static final h f9093a = new h();

        h() {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SelectVideoCoverActivity.kt */
    /* loaded from: classes2.dex */
    public static final class j implements e.f {
        j() {
        }

        @Override // com.monter.changeavaterview.e.f
        public final void a(Uri uri) {
            SelectVideoCoverActivity selectVideoCoverActivity = SelectVideoCoverActivity.this;
            Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
            selectVideoCoverActivity.c(uri.getPath());
        }
    }

    public View a(int i2) {
        if (this.v0 == null) {
            this.v0 = new HashMap();
        }
        View view = (View) this.v0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.v0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.v0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_select_video_cover;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void init() {
        super.init();
        this.o0 = getIntent().getStringExtra("videoPath");
        String stringExtra = getIntent().getStringExtra("is_long");
        if (stringExtra == null) {
            stringExtra = "1";
        }
        this.s0 = stringExtra;
        this.t0 = getIntent().getIntExtra("diamond_limit", tv.danmaku.ijk.media.player.h.i);
        this.r0 = getIntent().getBooleanExtra("isFromPostVideo", false);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvLocalPhoto), 0L, new c(), 1, null);
        com.niming.weipa.utils.i.a((ImageView) a(R.id.ivBack), 0L, new d(), 1, null);
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvNextStep), 0L, new e(), 1, null);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recycler_view);
        if (recyclerView == null) {
            Intrinsics.throwNpe();
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this.activity, 0, false));
        this.p0 = new com.niming.weipa.ui.record_video.a.c(this.activity);
        com.niming.weipa.ui.record_video.a.c cVar = this.p0;
        if (cVar == null) {
            Intrinsics.throwNpe();
        }
        cVar.a(new f());
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recycler_view);
        if (recyclerView2 == null) {
            Intrinsics.throwNpe();
        }
        recyclerView2.setAdapter(this.p0);
        File file = new File(this.o0);
        new Thread(new g(file.getParent(), file.getName())).start();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.r0) {
            a(this.o0, "", true);
        }
        super.onBackPressed();
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    private final void b(String str) {
        File[] files1 = new File(new File(str).getParent()).listFiles(b.f9091a);
        Intrinsics.checkExpressionValueIsNotNull(files1, "files1");
        for (File file : files1) {
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str) {
        File file;
        if (k0.b((CharSequence) str)) {
            if (!new File(str).exists()) {
                ToastUtils.c("选中图片已损坏,请重新选择", new Object[0]);
                return;
            }
            String str2 = file.getParent() + File.separator + "compress";
            a0.b(str2);
            top.zibin.luban.f.d(this.activity).b(str).a(100).c(str2).a(h.f9093a).a(new i(str)).b();
        }
    }

    /* compiled from: SelectVideoCoverActivity.kt */
    /* loaded from: classes2.dex */
    public static final class i implements top.zibin.luban.g {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f9095b;

        i(String str) {
            this.f9095b = str;
        }

        @Override // top.zibin.luban.g
        public void a(@NotNull File file) {
            Intrinsics.checkParameterIsNotNull(file, "file");
            LogUtils.b("===压缩后的图片地址:" + file.getPath());
            SelectVideoCoverActivity selectVideoCoverActivity = SelectVideoCoverActivity.this;
            String str = selectVideoCoverActivity.o0;
            String path = file.getPath();
            Intrinsics.checkExpressionValueIsNotNull(path, "file.path");
            selectVideoCoverActivity.a(str, path, false);
            PostVideoActivity.a aVar = PostVideoActivity.E0;
            Activity activity = ((com.niming.framework.base.BaseActivity) SelectVideoCoverActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity, SelectVideoCoverActivity.this.o0, file.getPath(), SelectVideoCoverActivity.this.q0, SelectVideoCoverActivity.this.t0, SelectVideoCoverActivity.this.s0);
            SelectVideoCoverActivity.this.finish();
        }

        @Override // top.zibin.luban.g
        public void onStart() {
        }

        @Override // top.zibin.luban.g
        public void a(@NotNull Throwable e) {
            Intrinsics.checkParameterIsNotNull(e, "e");
            LogUtils.b("===压缩失败" + e.getLocalizedMessage());
            PostVideoActivity.a aVar = PostVideoActivity.E0;
            Activity activity = ((com.niming.framework.base.BaseActivity) SelectVideoCoverActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity, SelectVideoCoverActivity.this.o0, this.f9095b, SelectVideoCoverActivity.this.q0, SelectVideoCoverActivity.this.t0, SelectVideoCoverActivity.this.s0);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull PostWorkEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.isCode(1) || event.isCode(2) || event.isCode(4)) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2, boolean z) {
        androidx.work.b a2 = new b.a().a(NetworkType.CONNECTED).a();
        Intrinsics.checkExpressionValueIsNotNull(a2, "Constraints.Builder().se…\n                .build()");
        androidx.work.d a3 = new d.a().a("imageCacheParent", str).a("deleteAll", z).a("filterImageUrl", str2).a();
        Intrinsics.checkExpressionValueIsNotNull(a3, "Data.Builder()\n         …\n                .build()");
        k a4 = new k.a(DeleteCoverCacheWork.class).a(a2).a(a3).a();
        Intrinsics.checkExpressionValueIsNotNull(a4, "OneTimeWorkRequest.Build…\n                .build()");
        q.e().a((s) a4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        e.C0282e eVar = new e.C0282e();
        if (Intrinsics.areEqual(this.s0, "1")) {
            eVar.a(375, 211, 750, 422);
        } else {
            eVar.a(375, CropImageView.U0, 750, 1000);
        }
        eVar.a(new j());
        eVar.a().show(getSupportFragmentManager(), "showSelectTopBgDialog");
    }
}
