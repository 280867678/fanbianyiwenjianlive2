package com.cgfay.scan.activity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import com.cgfay.scan.C1554R;
import com.cgfay.scan.adapter.PreviewPagerAdapter;
import com.cgfay.scan.engine.MediaScanParam;
import com.cgfay.scan.model.AlbumItem;
import com.cgfay.scan.model.MediaItem;
import com.cgfay.scan.scanner.MediaScanner;
import com.cgfay.scan.utils.FileUtils;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class MediaPreviewActivity extends AppCompatActivity implements ViewPager.OnPageChangeListener, MediaScanner.MediaScanCallbacks {
    public static final String CURRENT_ALBUM = "current_album";
    public static final String CURRENT_MEDIA = "current_media";
    public static final String CURRENT_POSITION = "current_position";
    private PreviewPagerAdapter mAdapter;
    private int mCurrentPosition = -1;
    private MediaScanner mMediaScanner;
    private ViewPager mPager;

    @Override // com.cgfay.scan.scanner.MediaScanner.MediaScanCallbacks
    public void onMediaScanReset() {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1554R.C1560layout.activity_media_preview);
        this.mPager = (ViewPager) findViewById(C1554R.C1558id.pager);
        this.mPager.addOnPageChangeListener(this);
        this.mAdapter = new PreviewPagerAdapter(getSupportFragmentManager());
        this.mPager.setAdapter(this.mAdapter);
        this.mMediaScanner = new MediaScanner(this, this);
        this.mMediaScanner.scanAlbum((AlbumItem) getIntent().getParcelableExtra(CURRENT_ALBUM));
        findViewById(C1554R.C1558id.btn_edit).setOnClickListener(new View.OnClickListener() { // from class: com.cgfay.scan.activity.MediaPreviewActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MediaScanParam.getInstance().mediaSelectedListener != null) {
                    MediaItem mediaItem = MediaPreviewActivity.this.mAdapter.getMediaItem(MediaPreviewActivity.this.mCurrentPosition);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(mediaItem.getContentUri());
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(FileUtils.getUriPath(MediaPreviewActivity.this, mediaItem.getContentUri()));
                    MediaScanParam.getInstance().mediaSelectedListener.onSelected(arrayList, arrayList2, mediaItem.isVideo());
                    MediaPreviewActivity.this.finish();
                }
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setForResult();
        super.onBackPressed();
    }

    private void setForResult() {
        Intent intent = new Intent();
        intent.putExtra(CURRENT_POSITION, this.mCurrentPosition);
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mMediaScanner.destroy();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        this.mCurrentPosition = i;
    }

    @Override // com.cgfay.scan.scanner.MediaScanner.MediaScanCallbacks
    public void onMediaScanFinish(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(MediaItem.valueOf(cursor));
        }
        if (!arrayList.isEmpty()) {
            PreviewPagerAdapter previewPagerAdapter = (PreviewPagerAdapter) this.mPager.getAdapter();
            previewPagerAdapter.addMediaItems(arrayList);
            previewPagerAdapter.notifyDataSetChanged();
            int indexOf = arrayList.indexOf((MediaItem) getIntent().getParcelableExtra(CURRENT_MEDIA));
            this.mPager.setCurrentItem(indexOf, false);
            this.mCurrentPosition = indexOf;
        }
    }
}
