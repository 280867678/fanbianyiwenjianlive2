package com.niming.weipa.p274ui.hot_video.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import com.lili.dwalulu.R;
import com.niming.framework.p267a.XStatusBarHelper;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p274ui.hot_video.HotVideoFragment;
import com.niming.weipa.p274ui.hot_video.VideoLoadModel;
import com.niming.weipa.p274ui.main.MainActivity;
import java.util.ArrayList;

/* renamed from: com.niming.weipa.ui.hot_video.activity.VideoListActivity */
/* loaded from: classes2.dex */
public class VideoListActivity extends BaseActivity {

    /* renamed from: a */
    private boolean f27704a = false;
    @BindView(R.id.back_button)
    FrameLayout flReturn;
    @BindView(R.id.fl_content)
    FrameLayout fl_content;
    @BindView(R.id.ll_title)
    LinearLayout llTitle;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_video_list;
    }

    /* renamed from: a */
    public static void m8048a(Activity activity, ArrayList<VideoInfo2> arrayList, int i, boolean z) {
        VideoLoadModel videoLoadModel = new VideoLoadModel();
        videoLoadModel.setVideoInfos(arrayList);
        videoLoadModel.setPosition(i);
        videoLoadModel.setAuth(true);
        videoLoadModel.setAllowLoadMore(false);
        videoLoadModel.setBackToMain(z);
        Intent intent = new Intent(activity, VideoListActivity.class);
        intent.putExtra("videoLoadModel", videoLoadModel);
        activity.startActivity(intent);
    }

    /* renamed from: a */
    public static void m8047a(Context context, ArrayList<VideoInfo2> arrayList, int i) {
        VideoLoadModel videoLoadModel = new VideoLoadModel();
        videoLoadModel.setVideoInfos(arrayList);
        videoLoadModel.setPosition(i);
        videoLoadModel.setAuth(true);
        videoLoadModel.setAllowLoadMore(false);
        Intent intent = new Intent(context, VideoListActivity.class);
        intent.putExtra("videoLoadModel", videoLoadModel);
        context.startActivity(intent);
    }

    /* renamed from: a */
    public static void m8046a(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2) {
        VideoLoadModel videoLoadModel = new VideoLoadModel();
        videoLoadModel.setVideoInfos(arrayList);
        videoLoadModel.setPosition(i);
        videoLoadModel.setCurrentPage(i2);
        videoLoadModel.setLoadDataType(16);
        videoLoadModel.setAuth(true);
        videoLoadModel.setAllowLoadMore(true);
        Intent intent = new Intent(context, VideoListActivity.class);
        intent.putExtra("videoLoadModel", videoLoadModel);
        context.startActivity(intent);
    }

    /* renamed from: b */
    public static void m8038b(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2) {
        VideoLoadModel videoLoadModel = new VideoLoadModel();
        videoLoadModel.setVideoInfos(arrayList);
        videoLoadModel.setPosition(i);
        videoLoadModel.setCurrentPage(i2);
        videoLoadModel.setLoadDataType(8);
        videoLoadModel.setAuth(true);
        videoLoadModel.setAllowLoadMore(true);
        Intent intent = new Intent(context, VideoListActivity.class);
        intent.putExtra("videoLoadModel", videoLoadModel);
        context.startActivity(intent);
    }

    /* renamed from: c */
    public static void m8035c(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2) {
        VideoLoadModel videoLoadModel = new VideoLoadModel();
        videoLoadModel.setVideoInfos(arrayList);
        videoLoadModel.setPosition(i);
        videoLoadModel.setCurrentPage(i2);
        videoLoadModel.setLoadDataType(8);
        videoLoadModel.setAuth(true);
        videoLoadModel.setAllowLoadMore(true);
        Intent intent = new Intent(context, VideoListActivity.class);
        intent.putExtra("videoLoadModel", videoLoadModel);
        context.startActivity(intent);
    }

    /* renamed from: d */
    public static void m8034d(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2) {
        VideoLoadModel videoLoadModel = new VideoLoadModel();
        videoLoadModel.setVideoInfos(arrayList);
        videoLoadModel.setPosition(i);
        videoLoadModel.setCurrentPage(i2);
        videoLoadModel.setLoadDataType(12);
        videoLoadModel.setAuth(true);
        videoLoadModel.setAllowLoadMore(true);
        Intent intent = new Intent(context, VideoListActivity.class);
        intent.putExtra("videoLoadModel", videoLoadModel);
        context.startActivity(intent);
    }

    /* renamed from: a */
    public static void m8045a(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2, int i3) {
        VideoLoadModel videoLoadModel = new VideoLoadModel();
        videoLoadModel.setVideoInfos(arrayList);
        videoLoadModel.setPosition(i2);
        videoLoadModel.setKeysId(i);
        videoLoadModel.setCurrentPage(i3);
        videoLoadModel.setLoadDataType(10);
        videoLoadModel.setAuth(true);
        videoLoadModel.setAllowLoadMore(true);
        Intent intent = new Intent(context, VideoListActivity.class);
        intent.putExtra("videoLoadModel", videoLoadModel);
        context.startActivity(intent);
    }

    /* renamed from: a */
    public static void m8042a(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2, boolean z) {
        Intent intent = new Intent(context, VideoListActivity.class);
        VideoLoadModel videoLoadModel = new VideoLoadModel();
        videoLoadModel.setVideoInfos(arrayList);
        videoLoadModel.setPosition(i);
        videoLoadModel.setAuth(true);
        videoLoadModel.setCurrentPage(i2);
        videoLoadModel.setAllowLoadMore(z);
        videoLoadModel.setLoadDataType(4);
        intent.putExtra("videoLoadModel", videoLoadModel);
        context.startActivity(intent);
    }

    /* renamed from: e */
    public static void m8033e(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2) {
        Intent intent = new Intent(context, VideoListActivity.class);
        VideoLoadModel videoLoadModel = new VideoLoadModel();
        videoLoadModel.setVideoInfos(arrayList);
        videoLoadModel.setPosition(i);
        videoLoadModel.setAuth(true);
        videoLoadModel.setCurrentPage(i2);
        videoLoadModel.setLoadDataType(9);
        intent.putExtra("videoLoadModel", videoLoadModel);
        context.startActivity(intent);
    }

    /* renamed from: f */
    public static void m8032f(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2) {
        Intent intent = new Intent(context, VideoListActivity.class);
        VideoLoadModel videoLoadModel = new VideoLoadModel();
        videoLoadModel.setVideoInfos(arrayList);
        videoLoadModel.setPosition(i);
        videoLoadModel.setAuth(true);
        videoLoadModel.setCurrentPage(i2);
        videoLoadModel.setLoadDataType(9);
        intent.putExtra("videoLoadModel", videoLoadModel);
        context.startActivity(intent);
    }

    /* renamed from: a */
    public static void m8044a(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2, int i3, int i4) {
        Intent intent = new Intent(context, VideoListActivity.class);
        VideoLoadModel videoLoadModel = new VideoLoadModel();
        videoLoadModel.setVideoInfos(arrayList);
        videoLoadModel.setPosition(i);
        videoLoadModel.setAuth(true);
        videoLoadModel.setCurrentPage(i2);
        videoLoadModel.setAllowLoadMore(true);
        videoLoadModel.setKeysId(i3);
        videoLoadModel.setLoadDataType(i4);
        intent.putExtra("videoLoadModel", videoLoadModel);
        context.startActivity(intent);
    }

    /* renamed from: b */
    public static void m8037b(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2, int i3, int i4) {
        Intent intent = new Intent(context, VideoListActivity.class);
        VideoLoadModel videoLoadModel = new VideoLoadModel();
        videoLoadModel.setVideoInfos(arrayList);
        videoLoadModel.setPosition(i);
        videoLoadModel.setAuth(true);
        videoLoadModel.setCurrentPage(i2);
        videoLoadModel.setAllowLoadMore(true);
        videoLoadModel.setKeysId(i3);
        videoLoadModel.setLoadDataType(i4);
        intent.putExtra("videoLoadModel", videoLoadModel);
        context.startActivity(intent);
    }

    /* renamed from: a */
    public static void m8043a(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2, String str, int i3) {
        Intent intent = new Intent(context, VideoListActivity.class);
        VideoLoadModel videoLoadModel = new VideoLoadModel();
        videoLoadModel.setVideoInfos(arrayList);
        videoLoadModel.setPosition(i);
        videoLoadModel.setAuth(true);
        videoLoadModel.setCurrentPage(i2);
        videoLoadModel.setAllowLoadMore(true);
        videoLoadModel.setKeyWord(str);
        videoLoadModel.setLoadDataType(i3);
        intent.putExtra("videoLoadModel", videoLoadModel);
        context.startActivity(intent);
    }

    /* renamed from: g */
    public static void m8031g(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2) {
        Intent intent = new Intent(context, VideoListActivity.class);
        VideoLoadModel videoLoadModel = new VideoLoadModel();
        videoLoadModel.setVideoInfos(arrayList);
        videoLoadModel.setPosition(i);
        videoLoadModel.setAuth(true);
        videoLoadModel.setAllowLoadMore(true);
        videoLoadModel.setLoadDataType(i2);
        intent.putExtra("videoLoadModel", videoLoadModel);
        context.startActivity(intent);
    }

    /* renamed from: b */
    public static void m8039b(Context context, ArrayList<VideoInfo2> arrayList, int i) {
        Intent intent = new Intent(context, VideoListActivity.class);
        VideoLoadModel videoLoadModel = new VideoLoadModel();
        videoLoadModel.setVideoInfos(arrayList);
        videoLoadModel.setPosition(i);
        videoLoadModel.setAuth(true);
        videoLoadModel.setAllowLoadMore(false);
        intent.putExtra("videoLoadModel", videoLoadModel);
        context.startActivity(intent);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        setTranslucentBar();
        XStatusBarHelper.m9750b(this.activity, this.llTitle);
        this.flReturn.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.activity.VideoListActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VideoListActivity.this.f27704a) {
                    VideoListActivity.this.m8049a();
                } else {
                    VideoListActivity.this.finish();
                }
            }
        });
        m8040b();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f27704a) {
            m8049a();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8049a() {
        MainActivity.m7649a(this.activity);
        finish();
    }

    /* renamed from: b */
    private void m8040b() {
        VideoLoadModel videoLoadModel = (VideoLoadModel) getIntent().getSerializableExtra("videoLoadModel");
        if (videoLoadModel != null) {
            this.f27704a = videoLoadModel.isBackToMain();
        }
        HotVideoFragment a = HotVideoFragment.m8028a(videoLoadModel);
        getSupportFragmentManager().mo33999a().m33850a(R.id.fl_content, a, a.getClass().getSimpleName()).mo33825h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        Fragment a = getSupportFragmentManager().mo33966a(HotVideoFragment.class.getSimpleName());
        if (a != null) {
            a.onActivityResult(i, i2, intent);
        }
    }
}
