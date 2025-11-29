package com.cgfay.scan.activity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.cgfay.scan.R;
import com.cgfay.scan.adapter.PreviewPagerAdapter;
import com.cgfay.scan.model.AlbumItem;
import com.cgfay.scan.model.MediaItem;
import com.cgfay.scan.scanner.MediaScanner;
import com.cgfay.scan.scanner.MediaScanner.MediaScanCallbacks;
import java.util.ArrayList;
import java.util.List;

public class MediaPreviewActivity extends AppCompatActivity implements OnPageChangeListener, MediaScanCallbacks {
    public static final String CURRENT_ALBUM = "current_album";
    public static final String CURRENT_MEDIA = "current_media";
    public static final String CURRENT_POSITION = "current_position";
    private PreviewPagerAdapter mAdapter;
    private int mCurrentPosition = -1;
    private MediaScanner mMediaScanner;
    private ViewPager mPager;

    public void onMediaScanReset() {
    }

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageScrolled(int i, float f, int i2) {
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_media_preview);
        this.mPager = (ViewPager) findViewById(R.id.pager);
        this.mPager.addOnPageChangeListener(this);
        this.mAdapter = new PreviewPagerAdapter(getSupportFragmentManager());
        this.mPager.setAdapter(this.mAdapter);
        this.mMediaScanner = new MediaScanner(this, this);
        this.mMediaScanner.scanAlbum((AlbumItem) getIntent().getParcelableExtra(CURRENT_ALBUM));
        findViewById(R.id.btn_edit).setOnClickListener(new MediaPreviewActivity$1(this));
    }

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

    protected void onDestroy() {
        super.onDestroy();
        this.mMediaScanner.destroy();
    }

    public void onPageSelected(int i) {
        this.mCurrentPosition = i;
    }

    public void onMediaScanFinish(Cursor cursor) {
        List arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(MediaItem.valueOf(cursor));
        }
        if (arrayList.isEmpty() == null) {
            PreviewPagerAdapter previewPagerAdapter = (PreviewPagerAdapter) this.mPager.getAdapter();
            previewPagerAdapter.addMediaItems(arrayList);
            previewPagerAdapter.notifyDataSetChanged();
            cursor = arrayList.indexOf((MediaItem) getIntent().getParcelableExtra(CURRENT_MEDIA));
            this.mPager.setCurrentItem(cursor, false);
            this.mCurrentPosition = cursor;
        }
    }
}
