package com.cgfay.scan.activity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.cgfay.scan.R;
import com.cgfay.scan.adapter.AlbumScanAdapter;
import com.cgfay.scan.adapter.MediaScanAdapter$OnCaptureClickListener;
import com.cgfay.scan.adapter.MediaScanAdapter$OnMediaItemSelectedListener;
import com.cgfay.scan.engine.MediaScanParam;
import com.cgfay.scan.fragment.MediaScanFragment;
import com.cgfay.scan.loader.impl.GlideMediaLoader;
import com.cgfay.scan.model.AlbumItem;
import com.cgfay.scan.model.MediaItem;
import com.cgfay.scan.scanner.AlbumScanner;
import com.cgfay.scan.scanner.AlbumScanner.AlbumScanCallbacks;
import com.cgfay.scan.utils.FileUtils;
import java.util.ArrayList;

public class MediaScanActivity extends AppCompatActivity implements AlbumScanCallbacks, MediaScanAdapter$OnCaptureClickListener, MediaScanAdapter$OnMediaItemSelectedListener {
    private static final int CURRENT_MEDIA = 1;
    private ImageView mAlbumArrow;
    private OnItemClickListener mAlbumItemClickListener = new MediaScanActivity$3(this);
    private AlbumScanAdapter mAlbumScanAdapter;
    private AlbumScanner mAlbumScanner;
    private TextView mAlbumTitle;
    private FrameLayout mLayoutAlbumSelect;
    private FrameLayout mLayoutContainer;
    private FrameLayout mLayoutEmptyPage;
    private RelativeLayout mLayoutTitle;
    private ListView mListAlbums;
    private int mPreviewPosition;
    private boolean mShowAlbumSelected;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_media_scan);
        this.mAlbumScanner = new AlbumScanner(this, this);
        this.mAlbumScanner.scanAlbums();
        initView();
    }

    private void initView() {
        this.mLayoutTitle = (RelativeLayout) findViewById(R.id.layout_album_title);
        this.mAlbumTitle = (TextView) findViewById(R.id.album_title);
        this.mAlbumArrow = (ImageView) findViewById(R.id.album_arrow);
        this.mLayoutContainer = (FrameLayout) findViewById(R.id.fragment_container);
        this.mLayoutEmptyPage = (FrameLayout) findViewById(R.id.layout_empty_page);
        this.mLayoutAlbumSelect = (FrameLayout) findViewById(R.id.layout_album_select);
        this.mAlbumScanAdapter = new AlbumScanAdapter(this, null, false);
        this.mListAlbums = (ListView) findViewById(R.id.lv_albums);
        this.mListAlbums.setAdapter(this.mAlbumScanAdapter);
        this.mListAlbums.setOnItemClickListener(this.mAlbumItemClickListener);
        this.mLayoutTitle.setOnClickListener(new MediaScanActivity$1(this));
    }

    protected void onDestroy() {
        super.onDestroy();
        AlbumScanner albumScanner = this.mAlbumScanner;
        if (albumScanner != null) {
            albumScanner.destroy();
        }
    }

    public void onAlbumScanFinish(Cursor cursor) {
        this.mAlbumScanAdapter.swapCursor(cursor);
        new Handler(Looper.getMainLooper()).post(new MediaScanActivity$2(this, cursor));
    }

    public void onAlbumScanReset() {
        CursorAdapter cursorAdapter = this.mAlbumScanAdapter;
        if (cursorAdapter != null) {
            cursorAdapter.swapCursor(null);
        }
    }

    private void showAlbumSelectPage(boolean z) {
        ImageView imageView = this.mAlbumArrow;
        imageView.setPivotX((float) (imageView.getWidth() / 2));
        imageView = this.mAlbumArrow;
        imageView.setPivotY((float) (imageView.getHeight() / 2));
        if (z) {
            this.mAlbumArrow.setRotation(180.0f);
            this.mLayoutAlbumSelect.setVisibility(0);
            return;
        }
        this.mAlbumArrow.setRotation(0.0f);
        this.mLayoutAlbumSelect.setVisibility(8);
    }

    private void onAlbumSelectedChanged(AlbumItem albumItem) {
        if (albumItem.isAll() && albumItem.isEmpty()) {
            showAlbumSelectPage(false);
            this.mLayoutContainer.setVisibility(8);
            this.mLayoutEmptyPage.setVisibility(0);
            return;
        }
        showAlbumSelectPage(false);
        this.mLayoutContainer.setVisibility(0);
        this.mLayoutEmptyPage.setVisibility(8);
        MediaScanParam.getInstance().mediaLoader = new GlideMediaLoader();
        MediaScanFragment mediaScanFragment = (MediaScanFragment) getSupportFragmentManager().findFragmentById(R.id.fragment_container);
        if (mediaScanFragment == null) {
            albumItem = MediaScanFragment.newInstance(albumItem);
            albumItem.addCaptureClickListener(this);
            albumItem.addMediaItemClickListener(this);
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, albumItem).commitAllowingStateLoss();
            return;
        }
        mediaScanFragment.updateAlbum(albumItem);
    }

    public void onCapture() {
        if (MediaScanParam.getInstance().captureListener != null) {
            MediaScanParam.getInstance().captureListener.onCapture();
        }
    }

    public void onMediaItemSelected(AlbumItem albumItem, MediaItem mediaItem, int i) {
        if (MediaScanParam.getInstance().mediaSelectedListener != null) {
            albumItem = new ArrayList();
            albumItem.add(mediaItem.getContentUri());
            i = new ArrayList();
            i.add(FileUtils.getUriPath(this, mediaItem.getContentUri()));
            MediaScanParam.getInstance().mediaSelectedListener.onSelected(albumItem, i, mediaItem.isVideo());
        }
        finish();
    }

    public void onMediaItemPreview(AlbumItem albumItem, MediaItem mediaItem, int i) {
        this.mPreviewPosition = i;
        i = new Intent(this, MediaPreviewActivity.class);
        i.putExtra(MediaPreviewActivity.CURRENT_ALBUM, albumItem);
        i.putExtra(MediaPreviewActivity.CURRENT_MEDIA, mediaItem);
        startActivityForResult(i, 1);
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            MediaScanFragment mediaScanFragment = (MediaScanFragment) getSupportFragmentManager().findFragmentById(R.id.fragment_container);
            if (mediaScanFragment != null) {
                mediaScanFragment.scrollToPosition(intent.getIntExtra(MediaPreviewActivity.CURRENT_POSITION, this.mPreviewPosition));
            }
        }
    }
}
