package com.cgfay.scan.fragment;

import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cgfay.scan.R;
import com.cgfay.scan.adapter.MediaScanAdapter;
import com.cgfay.scan.adapter.MediaScanAdapter$OnCaptureClickListener;
import com.cgfay.scan.adapter.MediaScanAdapter$OnMediaItemSelectedListener;
import com.cgfay.scan.engine.MediaScanParam;
import com.cgfay.scan.model.AlbumItem;
import com.cgfay.scan.model.MediaItem;
import com.cgfay.scan.scanner.MediaScanner;
import com.cgfay.scan.scanner.MediaScanner.MediaScanCallbacks;
import com.cgfay.scan.utils.SpanCountUtils;
import com.cgfay.scan.widget.MediaItemDecoration;

public class MediaScanFragment extends Fragment implements MediaScanCallbacks, MediaScanAdapter$OnCaptureClickListener, MediaScanAdapter$OnMediaItemSelectedListener {
    private static final String CURRENT_ALBUM = "current_album";
    private MediaScanAdapter mAdapter;
    private MediaScanAdapter$OnCaptureClickListener mCaptureClickListener;
    private Toast mErrorTips;
    private MediaScanAdapter$OnMediaItemSelectedListener mMediaItemSelectedListener;
    private MediaScanner mMediaScanner;
    private RecyclerView mRecyclerView;

    public static final MediaScanFragment newInstance(AlbumItem albumItem) {
        Fragment mediaScanFragment = new MediaScanFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("current_album", albumItem);
        mediaScanFragment.setArguments(bundle);
        return mediaScanFragment;
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_media_scan, viewGroup, false);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.media_view);
    }

    public void onActivityCreated(@Nullable Bundle bundle) {
        int calculateSpanCount;
        super.onActivityCreated(bundle);
        AlbumItem albumItem = (AlbumItem) getArguments().getParcelable("current_album");
        this.mAdapter = new MediaScanAdapter(getContext(), this.mRecyclerView);
        this.mAdapter.addCaptureClickListener(this);
        this.mAdapter.addOnMediaSelectedListener(this);
        this.mRecyclerView.setHasFixedSize(true);
        MediaScanParam instance = MediaScanParam.getInstance();
        if (instance.expectedItemSize > 0) {
            calculateSpanCount = SpanCountUtils.calculateSpanCount(getContext(), instance.expectedItemSize);
        } else {
            calculateSpanCount = instance.spanCount;
        }
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), calculateSpanCount));
        int i = instance.spaceSize;
        if (i <= 0) {
            i = getResources().getDimensionPixelSize(R.dimen.media_item_spacing);
        }
        this.mRecyclerView.addItemDecoration(new MediaItemDecoration(calculateSpanCount, i, false));
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mMediaScanner = new MediaScanner(getActivity(), this);
        this.mMediaScanner.scanAlbum(albumItem, MediaScanParam.getInstance().showCapture);
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.mMediaScanner.destroy();
    }

    public void updateAlbum(AlbumItem albumItem) {
        MediaScanner mediaScanner = this.mMediaScanner;
        if (mediaScanner != null) {
            mediaScanner.reScanAlbum(albumItem, MediaScanParam.getInstance().showCapture);
        }
    }

    public void scrollToPosition(int i) {
        this.mRecyclerView.scrollToPosition(i);
    }

    public void updateMediaData() {
        this.mAdapter.notifyDataSetChanged();
    }

    public void updateMediaData(Cursor cursor) {
        this.mAdapter.setCursor(cursor);
    }

    public void onMediaScanFinish(Cursor cursor) {
        updateMediaData(cursor);
    }

    public void onMediaScanReset() {
        updateMediaData(null);
    }

    public void onCapture() {
        MediaScanAdapter$OnCaptureClickListener mediaScanAdapter$OnCaptureClickListener = this.mCaptureClickListener;
        if (mediaScanAdapter$OnCaptureClickListener != null) {
            mediaScanAdapter$OnCaptureClickListener.onCapture();
        }
    }

    public void onMediaItemSelected(AlbumItem albumItem, MediaItem mediaItem, int i) {
        if (mediaItem.isGif() == null || MediaScanParam.getInstance().enableSelectGif != null) {
            albumItem = this.mMediaItemSelectedListener;
            if (albumItem != null) {
                albumItem.onMediaItemSelected((AlbumItem) getArguments().getParcelable("current_album"), mediaItem, i);
            }
            return;
        }
        albumItem = this.mErrorTips;
        if (albumItem != null) {
            albumItem.cancel();
        }
        this.mErrorTips = Toast.makeText(getContext(), "不支持Gif格式图片", null);
        this.mErrorTips.show();
    }

    public void onMediaItemPreview(AlbumItem albumItem, MediaItem mediaItem, int i) {
        albumItem = this.mMediaItemSelectedListener;
        if (albumItem != null) {
            albumItem.onMediaItemPreview((AlbumItem) getArguments().getParcelable("current_album"), mediaItem, i);
        }
    }

    public void addCaptureClickListener(MediaScanAdapter$OnCaptureClickListener mediaScanAdapter$OnCaptureClickListener) {
        this.mCaptureClickListener = mediaScanAdapter$OnCaptureClickListener;
    }

    public void addMediaItemClickListener(MediaScanAdapter$OnMediaItemSelectedListener mediaScanAdapter$OnMediaItemSelectedListener) {
        this.mMediaItemSelectedListener = mediaScanAdapter$OnMediaItemSelectedListener;
    }
}
