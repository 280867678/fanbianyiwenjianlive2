package com.niming.weipa.ui.record_video.activity;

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
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing_impl.ui.BoxingActivity;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.k0;
import com.blankj.utilcode.util.z0;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.db.PostWorkUtil;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.ui.profile.activity.UploadListActivity;
import com.niming.weipa.ui.record_video.SelectVideoCoverActivity;
import com.niming.weipa.ui.record_video.activity.PlayVideoActivity;
import com.niming.weipa.utils.i;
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

/* compiled from: PostVideoActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 *2\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0004H\u0002J\b\u0010\u0017\u001a\u00020\u0004H\u0016J\b\u0010\u0018\u001a\u00020\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\b\u0010\u001a\u001a\u00020\u0015H\u0002J\u0012\u0010\u001b\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\"\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\"H\u0014J\b\u0010#\u001a\u00020\u0015H\u0016J\u0010\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\"H\u0014J\b\u0010&\u001a\u00020\u0015H\u0002J\b\u0010'\u001a\u00020\u0015H\u0002J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/niming/weipa/ui/record_video/activity/PostVideoActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "coins_num", "", "coverPath", "", "diamond_limit", "duration", "", "is_long", "labelAdapter", "Lcom/niming/weipa/ui/record_video/adapter/PostVideoLabelAdapter;", "labelListString", "openType", "postWork", "Lcom/niming/weipa/model/PostWork;", "postWorkId", "videoPath", "videoTitle", "addInDraft", "", "getCoinsNum", "getViewRes", "init", "initCache", "initReaclearView", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onDestroy", "onNewIntent", "intent", "openGallery", "postVideo", "showCheckAlterDialog", FirebaseAnalytics.b.N, "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class PostVideoActivity extends BaseActivity {
    private static final int B0 = 0;
    private static final int C0 = 0;
    private static final int D0 = 1;
    public static final a E0 = new a(null);
    private HashMap A0;
    private String o0;
    private String p0;
    private com.niming.weipa.ui.record_video.a.b q0;
    private PostWork r0;
    private String s0;
    private String t0;
    private long u0;
    private long v0;
    private int w0;
    private int x0;
    private String y0 = "1";
    private int z0 = tv.danmaku.ijk.media.player.h.i;

    /* compiled from: PostVideoActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final void a(@NotNull Context context, @Nullable String str, @Nullable String str2, long j, int i, @NotNull String is_long) {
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

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Context context, @Nullable PostWork postWork, int i) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent(context, PostVideoActivity.class);
            intent.putExtra("postWork", postWork);
            intent.putExtra("open_type", 1);
            intent.putExtra("diamond_limit", i);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PostVideoActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends Lambda implements Function1<TextView, Unit> {
        b() {
            super(1);
        }

        public final void a(TextView textView) {
            ChooseTopicActivity.a(((com.niming.framework.base.BaseActivity) PostVideoActivity.this).activity);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PostVideoActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable s) {
            Intrinsics.checkParameterIsNotNull(s, "s");
            EditText editText = (EditText) PostVideoActivity.this.a(R.id.etContent);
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
            TextView textView = (TextView) PostVideoActivity.this.a(R.id.tvEtTextNum);
            if (textView == null) {
                Intrinsics.throwNpe();
            }
            textView.setText(length2 + "/20");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkParameterIsNotNull(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkParameterIsNotNull(s, "s");
        }
    }

    /* compiled from: PostVideoActivity.kt */
    /* loaded from: classes2.dex */
    static final class d extends Lambda implements Function1<TextView, Unit> {
        d() {
            super(1);
        }

        public final void a(TextView textView) {
            SelectVideoCoverActivity.a aVar = SelectVideoCoverActivity.y0;
            Activity activity = ((com.niming.framework.base.BaseActivity) PostVideoActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity, PostVideoActivity.this.o0, PostVideoActivity.this.y0, PostVideoActivity.this.z0, true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PostVideoActivity.kt */
    /* loaded from: classes2.dex */
    static final class e extends Lambda implements Function1<TextView, Unit> {
        e() {
            super(1);
        }

        public final void a(TextView textView) {
            PostVideoActivity.this.j();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PostVideoActivity.kt */
    /* loaded from: classes2.dex */
    static final class f extends Lambda implements Function1<TextView, Unit> {
        f() {
            super(1);
        }

        public final void a(TextView textView) {
            PostVideoActivity.this.c();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PostVideoActivity.kt */
    /* loaded from: classes2.dex */
    static final class g extends Lambda implements Function1<ImageView, Unit> {
        g() {
            super(1);
        }

        public final void a(ImageView imageView) {
            if (TextUtils.isEmpty(PostVideoActivity.this.o0)) {
                PostVideoActivity.this.i();
                return;
            }
            VideoInfo2 videoInfo2 = new VideoInfo2();
            videoInfo2.setId(0);
            videoInfo2.setTitle("");
            videoInfo2.setMu(PostVideoActivity.this.o0);
            videoInfo2.setSmu(PostVideoActivity.this.o0);
            videoInfo2.setDuration(0);
            videoInfo2.setCover("");
            PlayVideoActivity.a aVar = PlayVideoActivity.s0;
            Activity activity = ((com.niming.framework.base.BaseActivity) PostVideoActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity, videoInfo2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PostVideoActivity.kt */
    /* loaded from: classes2.dex */
    public static final class h implements AlterDialogFragment.b {
        h() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void a() {
            PostVideoActivity.this.finish();
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void b() {
            UploadListActivity.a aVar = UploadListActivity.r0;
            Activity activity = ((com.niming.framework.base.BaseActivity) PostVideoActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
            PostVideoActivity.this.finish();
        }
    }

    private final void h() {
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.q0 = new com.niming.weipa.ui.record_video.a.b(activity);
        RecyclerView rvLabel = (RecyclerView) a(R.id.rvLabel);
        Intrinsics.checkExpressionValueIsNotNull(rvLabel, "rvLabel");
        rvLabel.setAdapter(this.q0);
        RecyclerView rvLabel2 = (RecyclerView) a(R.id.rvLabel);
        Intrinsics.checkExpressionValueIsNotNull(rvLabel2, "rvLabel");
        rvLabel2.setLayoutManager(new LinearLayoutManager(this.activity, 0, false));
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(z0.a(5.0f));
        fVar.b(false);
        fVar.d(true);
        ((RecyclerView) a(R.id.rvLabel)).addItemDecoration(fVar);
        String str = this.s0;
        if (str != null) {
            List a2 = com.niming.framework.b.g.a(str, LabelTagInfoModel.class);
            com.niming.weipa.ui.record_video.a.b bVar = this.q0;
            if (bVar == null) {
                Intrinsics.throwNpe();
            }
            bVar.replaceAll(a2);
        }
        i.a((TextView) a(R.id.tvLabel), 0L, new b(), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.VIDEO);
        boxingConfig.d(1).i(15000).f(com.wechat.zeroone_twenty_five_0125.R.drawable.icon_img_placeholder).c(com.wechat.zeroone_twenty_five_0125.R.drawable.icon_img_placeholder);
        com.bilibili.boxing.b.a(boxingConfig).a(this.activity, BoxingActivity.class).a(this.activity, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        String str;
        EditText editText = (EditText) a(R.id.etContent);
        if (editText == null) {
            Intrinsics.throwNpe();
        }
        String obj = editText.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.c("请输入标题", new Object[0]);
            return;
        }
        com.niming.weipa.ui.record_video.a.b bVar = this.q0;
        if (bVar == null) {
            Intrinsics.throwNpe();
        }
        if (bVar.getData().size() == 0) {
            ToastUtils.c("请选择标签", new Object[0]);
        } else if (d() > this.z0) {
            ToastUtils.c("可设置价格区间 0-" + this.z0 + "钻石呢", new Object[0]);
        } else {
            long length = new File(this.o0).length();
            long length2 = new File(this.p0).length();
            com.niming.weipa.ui.record_video.a.b bVar2 = this.q0;
            if (bVar2 == null) {
                Intrinsics.throwNpe();
            }
            if (bVar2.getData().size() > 0) {
                com.niming.weipa.ui.record_video.a.b bVar3 = this.q0;
                if (bVar3 == null) {
                    Intrinsics.throwNpe();
                }
                str = com.niming.framework.b.g.a(bVar3.getData());
                Intrinsics.checkExpressionValueIsNotNull(str, "JSONUtil.toJSONString(labelAdapter!!.data)");
            } else {
                str = "";
            }
            PostWorkUtil.addWork(d(), this.y0, this.v0, obj, this.o0, this.p0, str, this.u0 / 1000, length2, length);
            if (this.w0 == 0) {
                b("将在后台上传视频,您可以在\n作品管理-上传列表\n查看进度");
            } else {
                finish();
            }
        }
    }

    public View a(int i) {
        if (this.A0 == null) {
            this.A0 = new HashMap();
        }
        View view = (View) this.A0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.A0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.A0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_post_video;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void init() {
        super.init();
        g();
        this.w0 = getIntent().getIntExtra("open_type", 0);
        int i = this.w0;
        if (i == 0) {
            this.o0 = getIntent().getStringExtra("videoPath");
            this.p0 = getIntent().getStringExtra("coverPath");
            String stringExtra = getIntent().getStringExtra("is_long");
            if (stringExtra == null) {
                stringExtra = "1";
            }
            this.y0 = stringExtra;
            this.z0 = getIntent().getIntExtra("diamond_limit", tv.danmaku.ijk.media.player.h.i);
            this.u0 = getIntent().getLongExtra("duration", 0L);
            this.v0 = 0L;
        } else if (i == 1) {
            PostWork postWork = (PostWork) getIntent().getSerializableExtra("postWork");
            if (postWork != null) {
                this.r0 = postWork;
                this.t0 = postWork.getContent();
                this.o0 = postWork.getLocalVideo();
                this.p0 = postWork.getLocalCover();
                this.v0 = postWork.getId();
                String topic_id = postWork.getTopic_id();
                Intrinsics.checkExpressionValueIsNotNull(topic_id, "postWork.topic_id");
                this.y0 = topic_id;
                this.s0 = postWork.getType();
                this.u0 = postWork.getDuration() * 1000;
            } else {
                this.o0 = getIntent().getStringExtra("videoPath");
                this.p0 = getIntent().getStringExtra("coverPath");
                String stringExtra2 = getIntent().getStringExtra("is_long");
                if (stringExtra2 == null) {
                    stringExtra2 = "1";
                }
                this.y0 = stringExtra2;
                this.z0 = getIntent().getIntExtra("diamond_limit", tv.danmaku.ijk.media.player.h.i);
                this.u0 = getIntent().getLongExtra("duration", 0L);
            }
        }
        Log.d("PostVideoActivity", "===videoPath:" + this.o0 + " coverPath:" + this.p0 + " duration = " + this.u0);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) a(R.id.titleView), Intrinsics.areEqual(this.y0, "1") ? "发布长视频" : "发布短视频");
        EditText editText = (EditText) a(R.id.etContent);
        if (editText == null) {
            Intrinsics.throwNpe();
        }
        editText.addTextChangedListener(new c());
        if (!TextUtils.isEmpty(this.t0)) {
            EditText editText2 = (EditText) a(R.id.etContent);
            if (editText2 == null) {
                Intrinsics.throwNpe();
            }
            editText2.setText(this.t0);
            EditText editText3 = (EditText) a(R.id.etContent);
            if (editText3 == null) {
                Intrinsics.throwNpe();
            }
            String str = this.t0;
            if (str == null) {
                Intrinsics.throwNpe();
            }
            editText3.setSelection(str.length());
        }
        com.niming.weipa.c.a.g(this.activity, this.p0, (ImageView) a(R.id.ivVideoCover));
        h();
        if (this.w0 == 1) {
            TextView textView = (TextView) a(R.id.tvSaveInLocal);
            if (textView == null) {
                Intrinsics.throwNpe();
            }
            textView.setText("更新草稿");
        } else {
            TextView textView2 = (TextView) a(R.id.tvSaveInLocal);
            if (textView2 == null) {
                Intrinsics.throwNpe();
            }
            textView2.setText("保存草稿");
        }
        i.a((TextView) a(R.id.tvChangeCover), 0L, new d(), 1, null);
        EditText etCoinsNum = (EditText) a(R.id.etCoinsNum);
        Intrinsics.checkExpressionValueIsNotNull(etCoinsNum, "etCoinsNum");
        etCoinsNum.setHint("可设置价格区间 0-" + this.z0 + "钻石");
        if (this.x0 != 0) {
            ((EditText) a(R.id.etCoinsNum)).setText(String.valueOf(this.x0));
        }
        i.a((TextView) a(R.id.btn_post_video), 0L, new e(), 1, null);
        i.a((TextView) a(R.id.tvSaveInLocal), 0L, new f(), 1, null);
        i.a((ImageView) a(R.id.ivVideoCover), 0L, new g(), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 0) {
            ArrayList<BaseMedia> a2 = com.bilibili.boxing.b.a(intent);
            if (!k0.a((Collection) a2)) {
                if (a2 == null) {
                    Intrinsics.throwNpe();
                }
                a2.get(0);
            }
        }
        if (i == 111 && i2 == 112 && intent != null) {
            this.s0 = intent.getStringExtra(ChooseTopicActivity.r0);
            List a3 = com.niming.framework.b.g.a(this.s0, LabelTagInfoModel.class);
            com.niming.weipa.ui.record_video.a.b bVar = this.q0;
            if (bVar == null) {
                Intrinsics.throwNpe();
            }
            bVar.replaceAll(a3);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        int i;
        Intrinsics.checkParameterIsNotNull(intent, "intent");
        finish();
        EditText editText = (EditText) a(R.id.etContent);
        if (editText == null) {
            Intrinsics.throwNpe();
        }
        intent.putExtra("videoTitle", editText.getText().toString());
        intent.putExtra("labelListString", this.s0);
        intent.putExtra("open_type", this.w0);
        intent.putExtra("is_long", this.y0);
        intent.putExtra("diamond_limit", this.z0);
        EditText etCoinsNum = (EditText) a(R.id.etCoinsNum);
        Intrinsics.checkExpressionValueIsNotNull(etCoinsNum, "etCoinsNum");
        if (TextUtils.isEmpty(etCoinsNum.getText().toString())) {
            i = 0;
        } else {
            EditText etCoinsNum2 = (EditText) a(R.id.etCoinsNum);
            Intrinsics.checkExpressionValueIsNotNull(etCoinsNum2, "etCoinsNum");
            i = Integer.parseInt(etCoinsNum2.getText().toString());
        }
        intent.putExtra("coins_num", i);
        startActivity(intent);
        LogUtils.b("onNewIntent");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        String str;
        EditText editText = (EditText) a(R.id.etContent);
        if (editText == null) {
            Intrinsics.throwNpe();
        }
        String obj = editText.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            com.niming.weipa.ui.record_video.a.b bVar = this.q0;
            if (bVar == null) {
                Intrinsics.throwNpe();
            }
            if (bVar.getData().size() == 0 && TextUtils.isEmpty(this.o0) && TextUtils.isEmpty(this.p0)) {
                ToastUtils.c("请至少编辑一项", new Object[0]);
                return;
            }
        }
        long length = new File(this.o0).length();
        long length2 = new File(this.p0).length();
        com.niming.weipa.ui.record_video.a.b bVar2 = this.q0;
        if (bVar2 == null) {
            Intrinsics.throwNpe();
        }
        if (bVar2.getData().size() > 0) {
            com.niming.weipa.ui.record_video.a.b bVar3 = this.q0;
            if (bVar3 == null) {
                Intrinsics.throwNpe();
            }
            str = com.niming.framework.b.g.a(bVar3.getData());
        } else {
            str = "";
        }
        PostWorkUtil.addWorkInDraft(d(), this.y0, this.v0, obj, this.o0, this.p0, str, this.u0 / 1000, length2, length);
        if (this.w0 == 0) {
            b("您可以在个人页面\n作品管理-上传列表\n查看草稿");
        } else {
            finish();
        }
    }

    private final int d() {
        EditText etCoinsNum = (EditText) a(R.id.etCoinsNum);
        Intrinsics.checkExpressionValueIsNotNull(etCoinsNum, "etCoinsNum");
        if (TextUtils.isEmpty(etCoinsNum.getText().toString())) {
            return 0;
        }
        EditText etCoinsNum2 = (EditText) a(R.id.etCoinsNum);
        Intrinsics.checkExpressionValueIsNotNull(etCoinsNum2, "etCoinsNum");
        return Integer.parseInt(etCoinsNum2.getText().toString());
    }

    private final void g() {
        this.t0 = getIntent().getStringExtra("videoTitle");
        this.s0 = getIntent().getStringExtra("labelListString");
        this.x0 = getIntent().getIntExtra("coins_num", 0);
        this.w0 = getIntent().getIntExtra("open_type", 0);
        this.z0 = getIntent().getIntExtra("diamond_limit", tv.danmaku.ijk.media.player.h.i);
    }

    private final void b(String str) {
        AlterDialogFragment.z0.a(str, "前往查看", "返回", false).b(new h()).show(getSupportFragmentManager(), "AlterDialogFragment");
    }
}
