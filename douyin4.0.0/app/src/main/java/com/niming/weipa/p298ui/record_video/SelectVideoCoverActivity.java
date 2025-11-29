package com.niming.weipa.p298ui.record_video;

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
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import com.blankj.utilcode.constant.TimeConstants;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.monter.changeavaterview.SelectPictureBottomDialog;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.PostWorkEvent;
import com.niming.weipa.model.SelectedCoverModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.record_video.activity.PostVideoActivity;
import com.niming.weipa.p298ui.record_video.p310a.SelectCoverAdapter;
import com.niming.weipa.utils.BitmapUtils;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.PathConstraints;
import com.niming.weipa.work.DeleteCoverCacheWork;
import com.wechat.gogogo_0423.R;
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
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import top.zibin.luban.CompressionPredicate;
import top.zibin.luban.Luban;
import top.zibin.luban.OnCompressListener;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: SelectVideoCoverActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 !2\u00020\u0001:\u0001!B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0006H\u0002J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\u0012\u0010\u0014\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\u0018\u001a\u00020\u0010H\u0016J\b\u0010\u0019\u001a\u00020\u0010H\u0016J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\b\u0010\u001d\u001a\u00020\u0010H\u0002J\"\u0010\u001e\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\fH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, m3940d2 = {"Lcom/niming/weipa/ui/record_video/SelectVideoCoverActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/record_video/adapter/SelectCoverAdapter;", "currentBitmap", "", "diamond_limit", "", "duration", "", "isFromPostVideo", "", "is_long", "videoPath", "deleteFileCache", "", "imageCacheParent", "getViewRes", "init", "initView", "savedInstanceState", "Landroid/os/Bundle;", "nextStep", "onBackPressed", "onDestroy", "onMessageEvent", NotificationCompat.f4165ai, "Lcom/niming/weipa/model/PostWorkEvent;", "showSelectTopBgDialog", "startClearCacheWork", "filterImageUrl", "deleteAll", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.record_video.SelectVideoCoverActivity */
/* loaded from: classes2.dex */
public final class SelectVideoCoverActivity extends BaseActivity {

    /* renamed from: a */
    public static final int f31803a = 949;

    /* renamed from: b */
    public static final int f31804b = 943;

    /* renamed from: c */
    public static final C6242a f31805c = new C6242a(null);

    /* renamed from: d */
    private String f31806d;

    /* renamed from: e */
    private SelectCoverAdapter f31807e;

    /* renamed from: f */
    private long f31808f;

    /* renamed from: g */
    private boolean f31809g;

    /* renamed from: h */
    private String f31810h = "0";

    /* renamed from: i */
    private int f31811i = IjkMediaCodecInfo.f37905e;

    /* renamed from: j */
    private String f31812j;

    /* renamed from: k */
    private HashMap f31813k;

    /* renamed from: a */
    public View m7591a(int i) {
        if (this.f31813k == null) {
            this.f31813k = new HashMap();
        }
        View view = (View) this.f31813k.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31813k.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m7592a() {
        HashMap hashMap = this.f31813k;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_select_video_cover;
    }

    /* compiled from: SelectVideoCoverActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.SelectVideoCoverActivity$c */
    /* loaded from: classes2.dex */
    static final class C6244c extends Lambda implements Function1<TextView, Unit> {
        C6244c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7565a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7565a(TextView textView) {
            SelectVideoCoverActivity.this.m7580b();
        }
    }

    /* compiled from: SelectVideoCoverActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.SelectVideoCoverActivity$d */
    /* loaded from: classes2.dex */
    static final class C6245d extends Lambda implements Function1<ImageView, Unit> {
        C6245d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m7564a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7564a(ImageView imageView) {
            SelectVideoCoverActivity.this.onBackPressed();
        }
    }

    /* compiled from: SelectVideoCoverActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.SelectVideoCoverActivity$e */
    /* loaded from: classes2.dex */
    static final class C6246e extends Lambda implements Function1<TextView, Unit> {
        C6246e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7563a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7563a(TextView textView) {
            SelectVideoCoverActivity selectVideoCoverActivity = SelectVideoCoverActivity.this;
            selectVideoCoverActivity.m7582a(selectVideoCoverActivity.f31812j);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        this.f31806d = getIntent().getStringExtra("videoPath");
        String stringExtra = getIntent().getStringExtra("is_long");
        if (stringExtra == null) {
            stringExtra = "1";
        }
        this.f31810h = stringExtra;
        this.f31811i = getIntent().getIntExtra("diamond_limit", IjkMediaCodecInfo.f37905e);
        this.f31809g = getIntent().getBooleanExtra("isFromPostVideo", false);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        C6545i.m6557a((TextView) m7591a(C5205R.C5207id.tvLocalPhoto), 0L, new C6244c(), 1, null);
        C6545i.m6557a((ImageView) m7591a(C5205R.C5207id.ivBack), 0L, new C6245d(), 1, null);
        C6545i.m6557a((TextView) m7591a(C5205R.C5207id.tvNextStep), 0L, new C6246e(), 1, null);
        RecyclerView recyclerView = (RecyclerView) m7591a(C5205R.C5207id.recycler_view);
        if (recyclerView == null) {
            Intrinsics.throwNpe();
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this.activity, 0, false));
        this.f31807e = new SelectCoverAdapter(this.activity);
        SelectCoverAdapter cVar = this.f31807e;
        if (cVar == null) {
            Intrinsics.throwNpe();
        }
        cVar.m7549a(new C6247f());
        RecyclerView recyclerView2 = (RecyclerView) m7591a(C5205R.C5207id.recycler_view);
        if (recyclerView2 == null) {
            Intrinsics.throwNpe();
        }
        recyclerView2.setAdapter(this.f31807e);
        File file = new File(this.f31806d);
        new Thread(new RunnableC6248g(file.getParent(), file.getName())).start();
    }

    /* compiled from: SelectVideoCoverActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "bitmap", "", "kotlin.jvm.PlatformType", "currentBitmap"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.SelectVideoCoverActivity$f */
    /* loaded from: classes2.dex */
    static final class C6247f implements SelectCoverAdapter.AbstractC6256a {
        C6247f() {
        }

        @Override // com.niming.weipa.p298ui.record_video.p310a.SelectCoverAdapter.AbstractC6256a
        /* renamed from: a */
        public final void mo7548a(String str) {
            SelectVideoCoverActivity.this.f31812j = str;
            ImageLoaderUtils.m11507b(SelectVideoCoverActivity.this.activity, SelectVideoCoverActivity.this.f31812j, (ImageView) SelectVideoCoverActivity.this.m7591a(C5205R.C5207id.iv_current_image));
        }
    }

    /* compiled from: SelectVideoCoverActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3940d2 = {"<anonymous>", "", "run"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.SelectVideoCoverActivity$g */
    /* loaded from: classes2.dex */
    static final class RunnableC6248g implements Runnable {

        /* renamed from: b */
        final /* synthetic */ String f31817b;

        /* renamed from: c */
        final /* synthetic */ String f31818c;

        RunnableC6248g(String str, String str2) {
            this.f31817b = str;
            this.f31818c = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    Uri.fromFile(new File(SelectVideoCoverActivity.this.f31806d));
                    mediaMetadataRetriever.setDataSource(SelectVideoCoverActivity.this.f31806d);
                    SelectVideoCoverActivity selectVideoCoverActivity = SelectVideoCoverActivity.this;
                    String extractMetadata = mediaMetadataRetriever.extractMetadata(9);
                    Intrinsics.checkExpressionValueIsNotNull(extractMetadata, "mMMR.extractMetadata(Med…er.METADATA_KEY_DURATION)");
                    selectVideoCoverActivity.f31808f = Long.parseLong(extractMetadata);
                    long j = 3000;
                    if (SelectVideoCoverActivity.this.f31808f <= 20000) {
                        j = 1000;
                    } else if (SelectVideoCoverActivity.this.f31808f > ((long) TimeConstants.f12254c)) {
                        j = DefaultRenderersFactory.f15193a;
                    }
                    int ceil = (int) Math.ceil((((float) SelectVideoCoverActivity.this.f31808f) * 1.0f) / ((float) j));
                    long j2 = 0;
                    for (final int i = 0; i < ceil; i++) {
                        if (j2 > SelectVideoCoverActivity.this.f31808f) {
                            j2 = SelectVideoCoverActivity.this.f31808f;
                        }
                        Log.d(SelectVideoCoverActivity.this.TAG, "getThumbnail()  [$i] time:$millSec");
                        Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(TimeUnit.MICROSECONDS.convert(j2, TimeUnit.MILLISECONDS));
                        String str = this.f31817b;
                        final String a = PathConstraints.m6401a(SelectVideoCoverActivity.this.activity, str, this.f31818c + "_" + i);
                        BitmapUtils.m6569b(SelectVideoCoverActivity.this.activity, a, frameAtTime);
                        SelectVideoCoverActivity.this.runOnUiThread(new Runnable() { // from class: com.niming.weipa.ui.record_video.SelectVideoCoverActivity.g.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                SelectedCoverModel selectedCoverModel = new SelectedCoverModel();
                                selectedCoverModel.setPath(a);
                                selectedCoverModel.setSelected(i == 0);
                                SelectCoverAdapter cVar = SelectVideoCoverActivity.this.f31807e;
                                if (cVar == null) {
                                    Intrinsics.throwNpe();
                                }
                                cVar.add(i, selectedCoverModel);
                            }
                        });
                        j2 += j;
                    }
                } catch (Exception e) {
                    LogUtils.m31391e(" Exception  " + e.getMessage());
                }
            } finally {
                mediaMetadataRetriever.release();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m7582a(String str) {
        File file;
        if (ObjectUtils.m30699b((CharSequence) str)) {
            if (!new File(str).exists()) {
                ToastUtils.m30052a("选中图片已损坏,请重新选择", new Object[0]);
                return;
            }
            String str2 = file.getParent() + File.separator + "compress";
            FileUtils.m28815e(str2);
            Luban.m480a(this.activity).m462a(str).m453b(100).m452b(str2).m460a(C6250h.f31822a).m457a(new C6251i(str)).m466a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SelectVideoCoverActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", FileDownloadModel.f27543e, "", "kotlin.jvm.PlatformType", "apply"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.SelectVideoCoverActivity$h */
    /* loaded from: classes2.dex */
    public static final class C6250h implements CompressionPredicate {

        /* renamed from: a */
        public static final C6250h f31822a = new C6250h();

        C6250h() {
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

    /* compiled from: SelectVideoCoverActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m3940d2 = {"com/niming/weipa/ui/record_video/SelectVideoCoverActivity$nextStep$2", "Ltop/zibin/luban/OnCompressListener;", "onError", "", "e", "", "onStart", "onSuccess", "file", "Ljava/io/File;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.SelectVideoCoverActivity$i */
    /* loaded from: classes2.dex */
    public static final class C6251i implements OnCompressListener {

        /* renamed from: b */
        final /* synthetic */ String f31824b;

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo441a() {
        }

        C6251i(String str) {
            this.f31824b = str;
        }

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo440a(@NotNull File file) {
            Intrinsics.checkParameterIsNotNull(file, "file");
            LogUtils.m31413b("===压缩后的图片地址:" + file.getPath());
            SelectVideoCoverActivity selectVideoCoverActivity = SelectVideoCoverActivity.this;
            String str = selectVideoCoverActivity.f31806d;
            String path = file.getPath();
            Intrinsics.checkExpressionValueIsNotNull(path, "file.path");
            selectVideoCoverActivity.m7581a(str, path, false);
            PostVideoActivity.C6265a aVar = PostVideoActivity.f31853a;
            Activity activity = SelectVideoCoverActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m7511a(activity, SelectVideoCoverActivity.this.f31806d, file.getPath(), SelectVideoCoverActivity.this.f31808f, SelectVideoCoverActivity.this.f31811i, SelectVideoCoverActivity.this.f31810h);
            SelectVideoCoverActivity.this.finish();
        }

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo439a(@NotNull Throwable e) {
            Intrinsics.checkParameterIsNotNull(e, "e");
            LogUtils.m31413b("===压缩失败" + e.getLocalizedMessage());
            PostVideoActivity.C6265a aVar = PostVideoActivity.f31853a;
            Activity activity = SelectVideoCoverActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m7511a(activity, SelectVideoCoverActivity.this.f31806d, this.f31824b, SelectVideoCoverActivity.this.f31808f, SelectVideoCoverActivity.this.f31811i, SelectVideoCoverActivity.this.f31810h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m7580b() {
        SelectPictureBottomDialog.C5050a aVar = new SelectPictureBottomDialog.C5050a();
        if (Intrinsics.areEqual(this.f31810h, "1")) {
            aVar.m12473a(375, 211, 750, 422);
        } else {
            aVar.m12473a(375, CropImageView.f35066b, 750, 1000);
        }
        aVar.m12472a(new C6252j());
        aVar.m12474a().show(getSupportFragmentManager(), "showSelectTopBgDialog");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SelectVideoCoverActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "uri", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "onSelectPicture"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.SelectVideoCoverActivity$j */
    /* loaded from: classes2.dex */
    public static final class C6252j implements SelectPictureBottomDialog.AbstractC5051b {
        C6252j() {
        }

        @Override // com.monter.changeavaterview.SelectPictureBottomDialog.AbstractC5051b
        /* renamed from: a */
        public final void mo7562a(Uri uri) {
            SelectVideoCoverActivity selectVideoCoverActivity = SelectVideoCoverActivity.this;
            Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
            selectVideoCoverActivity.m7582a(uri.getPath());
        }
    }

    /* renamed from: b */
    private final void m7577b(String str) {
        File[] files1 = new File(new File(str).getParent()).listFiles(C6243b.f31814a);
        Intrinsics.checkExpressionValueIsNotNull(files1, "files1");
        for (File file : files1) {
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* compiled from: SelectVideoCoverActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, m3940d2 = {"<anonymous>", "", "dir", "Ljava/io/File;", "kotlin.jvm.PlatformType", "name", "", "accept"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.SelectVideoCoverActivity$b */
    /* loaded from: classes2.dex */
    static final class C6243b implements FilenameFilter {

        /* renamed from: a */
        public static final C6243b f31814a = new C6243b();

        C6243b() {
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return (Intrinsics.areEqual("clip.mp4", str) ^ true) && (Intrinsics.areEqual("compress", str) ^ true);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m7590a(@NotNull PostWorkEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.isCode(1) || event.isCode(2) || event.isCode(4)) {
            finish();
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.f31809g) {
            m7581a(this.f31806d, "", true);
        }
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m7581a(String str, String str2, boolean z) {
        Constraints a = new Constraints.C1298a().m34924a(NetworkType.CONNECTED).m34927a();
        Intrinsics.checkExpressionValueIsNotNull(a, "Constraints.Builder().se…\n                .build()");
        Data a2 = new Data.C1300a().m34877a("imageCacheParent", str).m34876a("deleteAll", z).m34877a("filterImageUrl", str2).m34885a();
        Intrinsics.checkExpressionValueIsNotNull(a2, "Data.Builder()\n         …\n                .build()");
        OneTimeWorkRequest e = new OneTimeWorkRequest.C1412a(DeleteCoverCacheWork.class).m34344a(a).m34343a(a2).m34334e();
        Intrinsics.checkExpressionValueIsNotNull(e, "OneTimeWorkRequest.Build…\n                .build()");
        WorkManager.m34391a().m34386a((WorkRequest) e);
    }

    /* compiled from: SelectVideoCoverActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m3940d2 = {"Lcom/niming/weipa/ui/record_video/SelectVideoCoverActivity$Companion;", "", "()V", "REQUEST_CODE", "", "RESPONSE_CODE", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "videoPath", "", "is_long", "diamond_limit", "isFromPostVideo", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.SelectVideoCoverActivity$a */
    /* loaded from: classes2.dex */
    public static final class C6242a {
        private C6242a() {
        }

        public /* synthetic */ C6242a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m7567a(@NotNull Context context, @Nullable String str, @NotNull String is_long, int i, boolean z) {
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
}
