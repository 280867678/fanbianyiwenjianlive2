package com.niming.weipa.p298ui.record_video.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bilibili.boxing.Boxing;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing_impl.p137ui.BoxingActivity;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p297db.PostWorkUtil;
import com.niming.weipa.p298ui.profile.activity.UploadListActivity;
import com.niming.weipa.p298ui.record_video.SelectVideoCoverActivity;
import com.niming.weipa.p298ui.record_video.activity.PlayVideoActivity;
import com.niming.weipa.p298ui.record_video.adapter.PostVideoLabelAdapter;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: PostVideoActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 *2\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0004H\u0002J\b\u0010\u0017\u001a\u00020\u0004H\u0016J\b\u0010\u0018\u001a\u00020\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\b\u0010\u001a\u001a\u00020\u0015H\u0002J\u0012\u0010\u001b\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\"\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\"H\u0014J\b\u0010#\u001a\u00020\u0015H\u0016J\u0010\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\"H\u0014J\b\u0010&\u001a\u00020\u0015H\u0002J\b\u0010'\u001a\u00020\u0015H\u0002J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, m3940d2 = {"Lcom/niming/weipa/ui/record_video/activity/PostVideoActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "coins_num", "", "coverPath", "", "diamond_limit", "duration", "", "is_long", "labelAdapter", "Lcom/niming/weipa/ui/record_video/adapter/PostVideoLabelAdapter;", "labelListString", "openType", "postWork", "Lcom/niming/weipa/model/PostWork;", "postWorkId", "videoPath", "videoTitle", "addInDraft", "", "getCoinsNum", "getViewRes", "init", "initCache", "initReaclearView", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onDestroy", "onNewIntent", "intent", "openGallery", "postVideo", "showCheckAlterDialog", FirebaseAnalytics.C4375b.f24926N, "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.record_video.activity.PostVideoActivity */
/* loaded from: classes2.dex */
public final class PostVideoActivity extends BaseActivity {

    /* renamed from: a */
    public static final C6265a f31853a = new C6265a(null);

    /* renamed from: n */
    private static final int f31854n = 0;

    /* renamed from: o */
    private static final int f31855o = 0;

    /* renamed from: p */
    private static final int f31856p = 1;

    /* renamed from: b */
    private String f31857b;

    /* renamed from: c */
    private String f31858c;

    /* renamed from: d */
    private PostVideoLabelAdapter f31859d;

    /* renamed from: e */
    private PostWork f31860e;

    /* renamed from: f */
    private String f31861f;

    /* renamed from: g */
    private String f31862g;

    /* renamed from: h */
    private long f31863h;

    /* renamed from: i */
    private long f31864i;

    /* renamed from: j */
    private int f31865j;

    /* renamed from: k */
    private int f31866k;

    /* renamed from: l */
    private String f31867l = "1";

    /* renamed from: m */
    private int f31868m = IjkMediaCodecInfo.f37905e;

    /* renamed from: q */
    private HashMap f31869q;

    /* renamed from: a */
    public View m7531a(int i) {
        if (this.f31869q == null) {
            this.f31869q = new HashMap();
        }
        View view = (View) this.f31869q.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31869q.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m7532a() {
        HashMap hashMap = this.f31869q;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_post_video;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PostVideoActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.activity.PostVideoActivity$b */
    /* loaded from: classes2.dex */
    public static final class C6266b extends Lambda implements Function1<TextView, Unit> {
        C6266b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7510a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7510a(TextView textView) {
            ChooseTopicActivity.m7546a(PostVideoActivity.this.activity);
        }
    }

    /* compiled from: PostVideoActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.activity.PostVideoActivity$d */
    /* loaded from: classes2.dex */
    static final class C6268d extends Lambda implements Function1<TextView, Unit> {
        C6268d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7509a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7509a(TextView textView) {
            SelectVideoCoverActivity.C6242a aVar = SelectVideoCoverActivity.f31805c;
            Activity activity = PostVideoActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m7567a(activity, PostVideoActivity.this.f31857b, PostVideoActivity.this.f31867l, PostVideoActivity.this.f31868m, true);
        }
    }

    /* compiled from: PostVideoActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.activity.PostVideoActivity$e */
    /* loaded from: classes2.dex */
    static final class C6269e extends Lambda implements Function1<TextView, Unit> {
        C6269e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7508a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7508a(TextView textView) {
            PostVideoActivity.this.m7516f();
        }
    }

    /* compiled from: PostVideoActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.activity.PostVideoActivity$f */
    /* loaded from: classes2.dex */
    static final class C6270f extends Lambda implements Function1<TextView, Unit> {
        C6270f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7507a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7507a(TextView textView) {
            PostVideoActivity.this.m7520d();
        }
    }

    /* compiled from: PostVideoActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.activity.PostVideoActivity$g */
    /* loaded from: classes2.dex */
    static final class C6271g extends Lambda implements Function1<ImageView, Unit> {
        C6271g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m7506a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7506a(ImageView imageView) {
            if (TextUtils.isEmpty(PostVideoActivity.this.f31857b)) {
                PostVideoActivity.this.m7514g();
                return;
            }
            VideoInfo2 videoInfo2 = new VideoInfo2();
            videoInfo2.setId(0);
            videoInfo2.setTitle("");
            videoInfo2.setMu(PostVideoActivity.this.f31857b);
            videoInfo2.setSmu(PostVideoActivity.this.f31857b);
            videoInfo2.setDuration(0);
            videoInfo2.setCover("");
            PlayVideoActivity.C6264a aVar = PlayVideoActivity.f31851c;
            Activity activity = PostVideoActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m7533a(activity, videoInfo2);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        m7525b();
        this.f31865j = getIntent().getIntExtra("open_type", 0);
        int i = this.f31865j;
        if (i == 0) {
            this.f31857b = getIntent().getStringExtra("videoPath");
            this.f31858c = getIntent().getStringExtra("coverPath");
            String stringExtra = getIntent().getStringExtra("is_long");
            if (stringExtra == null) {
                stringExtra = "1";
            }
            this.f31867l = stringExtra;
            this.f31868m = getIntent().getIntExtra("diamond_limit", IjkMediaCodecInfo.f37905e);
            this.f31863h = getIntent().getLongExtra("duration", 0L);
            this.f31864i = 0L;
        } else if (i == 1) {
            PostWork postWork = (PostWork) getIntent().getSerializableExtra("postWork");
            if (postWork != null) {
                this.f31860e = postWork;
                this.f31862g = postWork.getContent();
                this.f31857b = postWork.getLocalVideo();
                this.f31858c = postWork.getLocalCover();
                this.f31864i = postWork.getId();
                String topic_id = postWork.getTopic_id();
                Intrinsics.checkExpressionValueIsNotNull(topic_id, "postWork.topic_id");
                this.f31867l = topic_id;
                this.f31861f = postWork.getType();
                this.f31863h = postWork.getDuration() * 1000;
            } else {
                this.f31857b = getIntent().getStringExtra("videoPath");
                this.f31858c = getIntent().getStringExtra("coverPath");
                String stringExtra2 = getIntent().getStringExtra("is_long");
                if (stringExtra2 == null) {
                    stringExtra2 = "1";
                }
                this.f31867l = stringExtra2;
                this.f31868m = getIntent().getIntExtra("diamond_limit", IjkMediaCodecInfo.f37905e);
                this.f31863h = getIntent().getLongExtra("duration", 0L);
            }
        }
        Log.d("PostVideoActivity", "===videoPath:" + this.f31857b + " coverPath:" + this.f31858c + " duration = " + this.f31863h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        int i;
        Intrinsics.checkParameterIsNotNull(intent, "intent");
        finish();
        EditText editText = (EditText) m7531a(C5205R.C5207id.etContent);
        if (editText == null) {
            Intrinsics.throwNpe();
        }
        intent.putExtra("videoTitle", editText.getText().toString());
        intent.putExtra("labelListString", this.f31861f);
        intent.putExtra("open_type", this.f31865j);
        intent.putExtra("is_long", this.f31867l);
        intent.putExtra("diamond_limit", this.f31868m);
        EditText etCoinsNum = (EditText) m7531a(C5205R.C5207id.etCoinsNum);
        Intrinsics.checkExpressionValueIsNotNull(etCoinsNum, "etCoinsNum");
        if (TextUtils.isEmpty(etCoinsNum.getText().toString())) {
            i = 0;
        } else {
            EditText etCoinsNum2 = (EditText) m7531a(C5205R.C5207id.etCoinsNum);
            Intrinsics.checkExpressionValueIsNotNull(etCoinsNum2, "etCoinsNum");
            i = Integer.parseInt(etCoinsNum2.getText().toString());
        }
        intent.putExtra("coins_num", i);
        startActivity(intent);
        LogUtils.m31413b("onNewIntent");
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    /* renamed from: b */
    private final void m7525b() {
        this.f31862g = getIntent().getStringExtra("videoTitle");
        this.f31861f = getIntent().getStringExtra("labelListString");
        this.f31866k = getIntent().getIntExtra("coins_num", 0);
        this.f31865j = getIntent().getIntExtra("open_type", 0);
        this.f31868m = getIntent().getIntExtra("diamond_limit", IjkMediaCodecInfo.f37905e);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) m7531a(C5205R.C5207id.titleView), Intrinsics.areEqual(this.f31867l, "1") ? "发布长视频" : "发布短视频");
        EditText editText = (EditText) m7531a(C5205R.C5207id.etContent);
        if (editText == null) {
            Intrinsics.throwNpe();
        }
        editText.addTextChangedListener(new C6267c());
        if (!TextUtils.isEmpty(this.f31862g)) {
            EditText editText2 = (EditText) m7531a(C5205R.C5207id.etContent);
            if (editText2 == null) {
                Intrinsics.throwNpe();
            }
            editText2.setText(this.f31862g);
            EditText editText3 = (EditText) m7531a(C5205R.C5207id.etContent);
            if (editText3 == null) {
                Intrinsics.throwNpe();
            }
            String str = this.f31862g;
            if (str == null) {
                Intrinsics.throwNpe();
            }
            editText3.setSelection(str.length());
        }
        ImageLoaderUtils.m11496h(this.activity, this.f31858c, (ImageView) m7531a(C5205R.C5207id.ivVideoCover));
        m7522c();
        if (this.f31865j == 1) {
            TextView textView = (TextView) m7531a(C5205R.C5207id.tvSaveInLocal);
            if (textView == null) {
                Intrinsics.throwNpe();
            }
            textView.setText("更新草稿");
        } else {
            TextView textView2 = (TextView) m7531a(C5205R.C5207id.tvSaveInLocal);
            if (textView2 == null) {
                Intrinsics.throwNpe();
            }
            textView2.setText("保存草稿");
        }
        C6545i.m6557a((TextView) m7531a(C5205R.C5207id.tvChangeCover), 0L, new C6268d(), 1, null);
        EditText etCoinsNum = (EditText) m7531a(C5205R.C5207id.etCoinsNum);
        Intrinsics.checkExpressionValueIsNotNull(etCoinsNum, "etCoinsNum");
        etCoinsNum.setHint("可设置价格区间 0-" + this.f31868m + "钻石");
        if (this.f31866k != 0) {
            ((EditText) m7531a(C5205R.C5207id.etCoinsNum)).setText(String.valueOf(this.f31866k));
        }
        C6545i.m6557a((TextView) m7531a(C5205R.C5207id.btn_post_video), 0L, new C6269e(), 1, null);
        C6545i.m6557a((TextView) m7531a(C5205R.C5207id.tvSaveInLocal), 0L, new C6270f(), 1, null);
        C6545i.m6557a((ImageView) m7531a(C5205R.C5207id.ivVideoCover), 0L, new C6271g(), 1, null);
    }

    /* compiled from: PostVideoActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J(\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, m3940d2 = {"com/niming/weipa/ui/record_video/activity/PostVideoActivity$initView$1", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", TtmlNode.f19458L, "", "count", "after", "onTextChanged", "before", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.activity.PostVideoActivity$c */
    /* loaded from: classes2.dex */
    public static final class C6267c implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkParameterIsNotNull(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkParameterIsNotNull(s, "s");
        }

        C6267c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable s) {
            Intrinsics.checkParameterIsNotNull(s, "s");
            EditText editText = (EditText) PostVideoActivity.this.m7531a(C5205R.C5207id.etContent);
            if (editText == null) {
                Intrinsics.throwNpe();
            }
            String obj = editText.getText().toString();
            int length = obj.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = obj.charAt(!z ? i : length) <= ' ';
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
            int length2 = obj.subSequence(i, length + 1).toString().length();
            TextView textView = (TextView) PostVideoActivity.this.m7531a(C5205R.C5207id.tvEtTextNum);
            if (textView == null) {
                Intrinsics.throwNpe();
            }
            textView.setText(length2 + "/20");
        }
    }

    /* renamed from: c */
    private final void m7522c() {
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f31859d = new PostVideoLabelAdapter(activity);
        RecyclerView rvLabel = (RecyclerView) m7531a(C5205R.C5207id.rvLabel);
        Intrinsics.checkExpressionValueIsNotNull(rvLabel, "rvLabel");
        rvLabel.setAdapter(this.f31859d);
        RecyclerView rvLabel2 = (RecyclerView) m7531a(C5205R.C5207id.rvLabel);
        Intrinsics.checkExpressionValueIsNotNull(rvLabel2, "rvLabel");
        rvLabel2.setLayoutManager(new LinearLayoutManager(this.activity, 0, false));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(5.0f));
        fVar.m6066a(false);
        fVar.m6065b(true);
        ((RecyclerView) m7531a(C5205R.C5207id.rvLabel)).addItemDecoration(fVar);
        String str = this.f31861f;
        if (str != null) {
            List b = JSONUtil.m12168b(str, LabelTagInfoModel.class);
            PostVideoLabelAdapter bVar = this.f31859d;
            if (bVar == null) {
                Intrinsics.throwNpe();
            }
            bVar.replaceAll(b);
        }
        C6545i.m6557a((TextView) m7531a(C5205R.C5207id.tvLabel), 0L, new C6266b(), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m7520d() {
        EditText editText = (EditText) m7531a(C5205R.C5207id.etContent);
        if (editText == null) {
            Intrinsics.throwNpe();
        }
        String obj = editText.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            PostVideoLabelAdapter bVar = this.f31859d;
            if (bVar == null) {
                Intrinsics.throwNpe();
            }
            if (bVar.getData().size() == 0 && TextUtils.isEmpty(this.f31857b) && TextUtils.isEmpty(this.f31858c)) {
                ToastUtils.m30052a("请至少编辑一项", new Object[0]);
                return;
            }
        }
        long length = new File(this.f31857b).length();
        long length2 = new File(this.f31858c).length();
        String str = "";
        PostVideoLabelAdapter bVar2 = this.f31859d;
        if (bVar2 == null) {
            Intrinsics.throwNpe();
        }
        if (bVar2.getData().size() > 0) {
            PostVideoLabelAdapter bVar3 = this.f31859d;
            if (bVar3 == null) {
                Intrinsics.throwNpe();
            }
            str = JSONUtil.m12170a(bVar3.getData());
        }
        PostWorkUtil.addWorkInDraft(m7518e(), this.f31867l, this.f31864i, obj, this.f31857b, this.f31858c, str, this.f31863h / 1000, length2, length);
        if (this.f31865j == 0) {
            m7526a("您可以在个人页面\n作品管理-上传列表\n查看草稿");
        } else {
            finish();
        }
    }

    /* renamed from: e */
    private final int m7518e() {
        EditText etCoinsNum = (EditText) m7531a(C5205R.C5207id.etCoinsNum);
        Intrinsics.checkExpressionValueIsNotNull(etCoinsNum, "etCoinsNum");
        if (TextUtils.isEmpty(etCoinsNum.getText().toString())) {
            return 0;
        }
        EditText etCoinsNum2 = (EditText) m7531a(C5205R.C5207id.etCoinsNum);
        Intrinsics.checkExpressionValueIsNotNull(etCoinsNum2, "etCoinsNum");
        return Integer.parseInt(etCoinsNum2.getText().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public final void m7516f() {
        EditText editText = (EditText) m7531a(C5205R.C5207id.etContent);
        if (editText == null) {
            Intrinsics.throwNpe();
        }
        String obj = editText.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.m30052a("请输入标题", new Object[0]);
            return;
        }
        PostVideoLabelAdapter bVar = this.f31859d;
        if (bVar == null) {
            Intrinsics.throwNpe();
        }
        if (bVar.getData().size() == 0) {
            ToastUtils.m30052a("请选择标签", new Object[0]);
        } else if (m7518e() > this.f31868m) {
            ToastUtils.m30052a("可设置价格区间 0-" + this.f31868m + "钻石呢", new Object[0]);
        } else {
            long length = new File(this.f31857b).length();
            long length2 = new File(this.f31858c).length();
            String str = "";
            PostVideoLabelAdapter bVar2 = this.f31859d;
            if (bVar2 == null) {
                Intrinsics.throwNpe();
            }
            if (bVar2.getData().size() > 0) {
                PostVideoLabelAdapter bVar3 = this.f31859d;
                if (bVar3 == null) {
                    Intrinsics.throwNpe();
                }
                String a = JSONUtil.m12170a(bVar3.getData());
                Intrinsics.checkExpressionValueIsNotNull(a, "JSONUtil.toJSONString(labelAdapter!!.data)");
                str = a;
            }
            PostWorkUtil.addWork(m7518e(), this.f31867l, this.f31864i, obj, this.f31857b, this.f31858c, str, this.f31863h / 1000, length2, length);
            if (this.f31865j == 0) {
                m7526a("将在后台上传视频,您可以在\n作品管理-上传列表\n查看进度");
            } else {
                finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public final void m7514g() {
        BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.VIDEO);
        boxingConfig.m31833e(1).m31837c(15000).m31831f(R.drawable.icon_img_placeholder).m31825i(R.drawable.icon_img_placeholder);
        Boxing.m31905a(boxingConfig).m31914a(this.activity, BoxingActivity.class).m31918a(this.activity, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 0) {
            ArrayList<BaseMedia> a = Boxing.m31910a(intent);
            if (!ObjectUtils.m30709a((Collection) a)) {
                if (a == null) {
                    Intrinsics.throwNpe();
                }
                a.get(0);
            }
        }
        if (i == 111 && i2 == 112 && intent != null) {
            this.f31861f = intent.getStringExtra(ChooseTopicActivity.f31836c);
            List b = JSONUtil.m12168b(this.f31861f, LabelTagInfoModel.class);
            PostVideoLabelAdapter bVar = this.f31859d;
            if (bVar == null) {
                Intrinsics.throwNpe();
            }
            bVar.replaceAll(b);
        }
    }

    /* compiled from: PostVideoActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/record_video/activity/PostVideoActivity$showCheckAlterDialog$1", "Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.activity.PostVideoActivity$h */
    /* loaded from: classes2.dex */
    public static final class C6272h implements AlterDialogFragment.AbstractC5261b {
        C6272h() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: a */
        public void mo6425a() {
            UploadListActivity.C6029a aVar = UploadListActivity.f31302a;
            Activity activity = PostVideoActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m8378a(activity);
            PostVideoActivity.this.finish();
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: b */
        public void mo6424b() {
            PostVideoActivity.this.finish();
        }
    }

    /* renamed from: a */
    private final void m7526a(String str) {
        AlterDialogFragment.f29350e.m11121a(str, "前往查看", "返回", false).m11137b(new C6272h()).show(getSupportFragmentManager(), "AlterDialogFragment");
    }

    /* compiled from: PostVideoActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J:\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\fJ \u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0010\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m3940d2 = {"Lcom/niming/weipa/ui/record_video/activity/PostVideoActivity$Companion;", "", "()V", "OPEN_TYPE_COMMON", "", "OPEN_TYPE_DRAFT", "REQUEST_CODE", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "videoPath", "", "coverPath", "duration", "", "diamond_limit", "is_long", "startForDraft", "postWork", "Lcom/niming/weipa/model/PostWork;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.activity.PostVideoActivity$a */
    /* loaded from: classes2.dex */
    public static final class C6265a {
        private C6265a() {
        }

        public /* synthetic */ C6265a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m7511a(@NotNull Context context, @Nullable String str, @Nullable String str2, long j, int i, @NotNull String is_long) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(is_long, "is_long");
            Intent intent = new Intent(context, PostVideoActivity.class);
            intent.putExtra("videoPath", str);
            intent.putExtra("coverPath", str2);
            intent.putExtra("duration", j);
            intent.putExtra("is_long", is_long);
            intent.putExtra("diamond_limit", i);
            intent.putExtra("open_type", 0);
            context.startActivity(intent);
        }

        /* renamed from: a */
        public final void m7512a(@NotNull Context context, @Nullable PostWork postWork, int i) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent(context, PostVideoActivity.class);
            intent.putExtra("postWork", postWork);
            intent.putExtra("open_type", 1);
            intent.putExtra("diamond_limit", i);
            context.startActivity(intent);
        }
    }
}
