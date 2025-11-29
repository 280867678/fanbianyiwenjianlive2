package com.cgfay.scan.fragment;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.cgfay.scan.R;
import com.cgfay.scan.engine.MediaScanParam;
import com.cgfay.scan.model.MediaItem;
import com.cgfay.scan.utils.MediaMetadataUtils;

public class PreviewFragment extends Fragment {
    private static final String CURRENT_MEDIA = "current_media";
    private ImageView mImageView;
    private ImageView mPlayView;
    private VideoView mVideoView;

    public static PreviewFragment newInstance(MediaItem mediaItem) {
        Fragment previewFragment = new PreviewFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("current_media", mediaItem);
        previewFragment.setArguments(bundle);
        return previewFragment;
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_preview, viewGroup, false);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        MediaItem mediaItem = (MediaItem) getArguments().getParcelable("current_media");
        if (mediaItem != null) {
            this.mPlayView = (ImageView) view.findViewById(R.id.iv_play);
            if (mediaItem.isImage()) {
                this.mImageView = (ImageView) view.findViewById(R.id.image_view);
                view = MediaMetadataUtils.getBitmapSize(mediaItem.getContentUri(), getActivity());
                if (mediaItem.isGif()) {
                    MediaScanParam.getInstance().mediaLoader.loadGif(getContext(), view.x, view.y, this.mImageView, mediaItem.getContentUri());
                } else {
                    MediaScanParam.getInstance().mediaLoader.loadImage(getContext(), view.x, view.y, this.mImageView, mediaItem.getContentUri());
                }
                this.mImageView.setVisibility(0);
                this.mPlayView.setVisibility(8);
            } else {
                this.mVideoView = (VideoView) view.findViewById(R.id.video_view);
                this.mVideoView.setVisibility(0);
                setupVideo(mediaItem.getContentUri());
                this.mVideoView.setOnClickListener(new PreviewFragment$1(this));
                this.mPlayView.setVisibility(0);
                this.mPlayView.setOnClickListener(new PreviewFragment$2(this));
            }
        }
    }

    private void setupVideo(Uri uri) {
        this.mVideoView.setOnPreparedListener(new PreviewFragment$3(this));
        this.mVideoView.setOnCompletionListener(new PreviewFragment$4(this));
        this.mVideoView.setOnErrorListener(new PreviewFragment$5(this));
        this.mVideoView.setVideoURI(uri);
    }

    public void onResume() {
        super.onResume();
        VideoView videoView = this.mVideoView;
        if (videoView != null && !videoView.isPlaying()) {
            this.mVideoView.resume();
        }
    }

    public void onPause() {
        super.onPause();
        VideoView videoView = this.mVideoView;
        if (videoView != null && videoView.canPause()) {
            this.mVideoView.pause();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        VideoView videoView = this.mVideoView;
        if (videoView != null) {
            videoView.stopPlayback();
        }
    }
}
