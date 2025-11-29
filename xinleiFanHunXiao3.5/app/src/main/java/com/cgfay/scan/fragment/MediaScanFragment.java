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
import com.cgfay.scan.C1554R;
import com.cgfay.scan.adapter.MediaScanAdapter;
import com.cgfay.scan.engine.MediaScanParam;
import com.cgfay.scan.model.AlbumItem;
import com.cgfay.scan.model.MediaItem;
import com.cgfay.scan.scanner.MediaScanner;
import com.cgfay.scan.utils.SpanCountUtils;
import com.cgfay.scan.widget.MediaItemDecoration;

/* loaded from: classes7.dex */
public class MediaScanFragment extends Fragment implements MediaScanner.MediaScanCallbacks, MediaScanAdapter.OnCaptureClickListener, MediaScanAdapter.OnMediaItemSelectedListener {
    private static final String CURRENT_ALBUM = "current_album";
    private MediaScanAdapter mAdapter;
    private MediaScanAdapter.OnCaptureClickListener mCaptureClickListener;
    private Toast mErrorTips;
    private MediaScanAdapter.OnMediaItemSelectedListener mMediaItemSelectedListener;
    private MediaScanner mMediaScanner;
    private RecyclerView mRecyclerView;

    public static final MediaScanFragment newInstance(AlbumItem albumItem) {
        MediaScanFragment mediaScanFragment = new MediaScanFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("current_album", albumItem);
        mediaScanFragment.setArguments(bundle);
        return mediaScanFragment;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C1554R.C1560layout.fragment_media_scan, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mRecyclerView = (RecyclerView) view.findViewById(C1554R.C1558id.media_view);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        int i;
        super.onActivityCreated(bundle);
        AlbumItem albumItem = (AlbumItem) getArguments().getParcelable("current_album");
        this.mAdapter = new MediaScanAdapter(getContext(), this.mRecyclerView);
        this.mAdapter.addCaptureClickListener(this);
        this.mAdapter.addOnMediaSelectedListener(this);
        this.mRecyclerView.setHasFixedSize(true);
        MediaScanParam instance = MediaScanParam.getInstance();
        if (instance.expectedItemSize > 0) {
            i = SpanCountUtils.calculateSpanCount(getContext(), instance.expectedItemSize);
        } else {
            i = instance.spanCount;
        }
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), i));
        int i2 = instance.spaceSize;
        if (i2 <= 0) {
            i2 = getResources().getDimensionPixelSize(C1554R.dimen.media_item_spacing);
        }
        this.mRecyclerView.addItemDecoration(new MediaItemDecoration(i, i2, false));
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mMediaScanner = new MediaScanner(getActivity(), this);
        this.mMediaScanner.scanAlbum(albumItem, MediaScanParam.getInstance().showCapture);
    }

    @Override // androidx.fragment.app.Fragment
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

    @Override // com.cgfay.scan.scanner.MediaScanner.MediaScanCallbacks
    public void onMediaScanFinish(Cursor cursor) {
        updateMediaData(cursor);
    }

    @Override // com.cgfay.scan.scanner.MediaScanner.MediaScanCallbacks
    public void onMediaScanReset() {
        updateMediaData(null);
    }

    @Override // com.cgfay.scan.adapter.MediaScanAdapter.OnCaptureClickListener
    public void onCapture() {
        MediaScanAdapter.OnCaptureClickListener onCaptureClickListener = this.mCaptureClickListener;
        if (onCaptureClickListener != null) {
            onCaptureClickListener.onCapture();
        }
    }

    @Override // com.cgfay.scan.adapter.MediaScanAdapter.OnMediaItemSelectedListener
    public void onMediaItemSelected(AlbumItem albumItem, MediaItem mediaItem, int i) {
        if (!mediaItem.isGif() || MediaScanParam.getInstance().enableSelectGif) {
            MediaScanAdapter.OnMediaItemSelectedListener onMediaItemSelectedListener = this.mMediaItemSelectedListener;
            if (onMediaItemSelectedListener != null) {
                onMediaItemSelectedListener.onMediaItemSelected((AlbumItem) getArguments().getParcelable("current_album"), mediaItem, i);
                return;
            }
            return;
        }
        Toast toast = this.mErrorTips;
        if (toast != null) {
            toast.cancel();
        }
        this.mErrorTips = Toast.makeText(getContext(), "不支持Gif格式图片", 0);
        this.mErrorTips.show();
    }

    @Override // com.cgfay.scan.adapter.MediaScanAdapter.OnMediaItemSelectedListener
    public void onMediaItemPreview(AlbumItem albumItem, MediaItem mediaItem, int i) {
        MediaScanAdapter.OnMediaItemSelectedListener onMediaItemSelectedListener = this.mMediaItemSelectedListener;
        if (onMediaItemSelectedListener != null) {
            onMediaItemSelectedListener.onMediaItemPreview((AlbumItem) getArguments().getParcelable("current_album"), mediaItem, i);
        }
    }

    public void addCaptureClickListener(MediaScanAdapter.OnCaptureClickListener onCaptureClickListener) {
        this.mCaptureClickListener = onCaptureClickListener;
    }

    public void addMediaItemClickListener(MediaScanAdapter.OnMediaItemSelectedListener onMediaItemSelectedListener) {
        this.mMediaItemSelectedListener = onMediaItemSelectedListener;
    }
}
