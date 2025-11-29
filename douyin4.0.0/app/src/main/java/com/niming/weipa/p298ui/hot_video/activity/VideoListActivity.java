package com.niming.weipa.p298ui.hot_video.activity;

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
import com.niming.framework.p291a.XStatusBarHelper;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p298ui.hot_video.HotShortVideoFragment;
import com.niming.weipa.p298ui.hot_video.VideoLoadModel;
import com.niming.weipa.p298ui.main.MainActivity3;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;

/* renamed from: com.niming.weipa.ui.hot_video.activity.VideoListActivity */
/* loaded from: classes2.dex */
public class VideoListActivity extends BaseActivity {

    /* renamed from: a */
    private boolean f30671a = false;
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
    public static void m9163a(Activity activity, ArrayList<VideoInfo2> arrayList, int i, boolean z) {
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
    public static void m9162a(Context context, ArrayList<VideoInfo2> arrayList, int i) {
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
    public static void m9161a(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2) {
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
    public static void m9153b(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2) {
        VideoLoadModel videoLoadModel = new VideoLoadModel();
        videoLoadModel.setVideoInfos(arrayList);
        videoLoadModel.setPosition(i);
        videoLoadModel.setCurrentPage(i2);
        videoLoadModel.setLoadDataType(19);
        videoLoadModel.setAuth(true);
        videoLoadModel.setAllowLoadMore(false);
        Intent intent = new Intent(context, VideoListActivity.class);
        intent.putExtra("videoLoadModel", videoLoadModel);
        context.startActivity(intent);
    }

    /* renamed from: c */
    public static void m9150c(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2) {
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
    public static void m9149d(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2) {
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

    /* renamed from: e */
    public static void m9148e(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2) {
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
    public static void m9160a(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2, int i3) {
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
    public static void m9157a(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2, boolean z) {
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

    /* renamed from: f */
    public static void m9147f(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2) {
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

    /* renamed from: g */
    public static void m9146g(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2) {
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
    public static void m9159a(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2, int i3, int i4) {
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
    public static void m9152b(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2, int i3, int i4) {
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
    public static void m9158a(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2, String str, int i3) {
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

    /* renamed from: h */
    public static void m9145h(Context context, ArrayList<VideoInfo2> arrayList, int i, int i2) {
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
    public static void m9154b(Context context, ArrayList<VideoInfo2> arrayList, int i) {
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
        XStatusBarHelper.m12140b(this.activity, this.llTitle);
        this.flReturn.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.activity.VideoListActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VideoListActivity.this.f30671a) {
                    VideoListActivity.this.m9164a();
                } else {
                    VideoListActivity.this.finish();
                }
            }
        });
        m9155b();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f30671a) {
            m9164a();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9164a() {
        MainActivity3.m8667a(this.activity);
        finish();
    }

    /* renamed from: b */
    private void m9155b() {
        VideoLoadModel videoLoadModel = (VideoLoadModel) getIntent().getSerializableExtra("videoLoadModel");
        if (videoLoadModel != null) {
            this.f30671a = videoLoadModel.isBackToMain();
        }
        HotShortVideoFragment a = HotShortVideoFragment.m9102a(videoLoadModel);
        getSupportFragmentManager().mo37677a().m37528a(R.id.fl_content, a, a.getClass().getSimpleName()).mo37503h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        Fragment a = getSupportFragmentManager().mo37644a(HotShortVideoFragment.class.getSimpleName());
        if (a != null) {
            a.onActivityResult(i, i2, intent);
        }
    }
}
