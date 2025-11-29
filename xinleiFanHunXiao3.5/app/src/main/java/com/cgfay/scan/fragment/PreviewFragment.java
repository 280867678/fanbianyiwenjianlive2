package com.cgfay.scan.fragment;

import android.graphics.Point;
import android.media.MediaPlayer;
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
import com.cgfay.scan.C1554R;
import com.cgfay.scan.engine.MediaScanParam;
import com.cgfay.scan.model.MediaItem;
import com.cgfay.scan.utils.MediaMetadataUtils;

/* loaded from: classes7.dex */
public class PreviewFragment extends Fragment {
    private static final String CURRENT_MEDIA = "current_media";
    private ImageView mImageView;
    private ImageView mPlayView;
    private VideoView mVideoView;

    public static PreviewFragment newInstance(MediaItem mediaItem) {
        PreviewFragment previewFragment = new PreviewFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("current_media", mediaItem);
        previewFragment.setArguments(bundle);
        return previewFragment;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C1554R.C1560layout.fragment_preview, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        MediaItem mediaItem = (MediaItem) getArguments().getParcelable("current_media");
        if (mediaItem != null) {
            this.mPlayView = (ImageView) view.findViewById(C1554R.C1558id.iv_play);
            if (mediaItem.isImage()) {
                this.mImageView = (ImageView) view.findViewById(C1554R.C1558id.image_view);
                Point bitmapSize = MediaMetadataUtils.getBitmapSize(mediaItem.getContentUri(), getActivity());
                if (mediaItem.isGif()) {
                    MediaScanParam.getInstance().mediaLoader.loadGif(getContext(), bitmapSize.x, bitmapSize.y, this.mImageView, mediaItem.getContentUri());
                } else {
                    MediaScanParam.getInstance().mediaLoader.loadImage(getContext(), bitmapSize.x, bitmapSize.y, this.mImageView, mediaItem.getContentUri());
                }
                this.mImageView.setVisibility(0);
                this.mPlayView.setVisibility(8);
                return;
            }
            this.mVideoView = (VideoView) view.findViewById(C1554R.C1558id.video_view);
            this.mVideoView.setVisibility(0);
            setupVideo(mediaItem.getContentUri());
            this.mVideoView.setOnClickListener(new View.OnClickListener() { // from class: com.cgfay.scan.fragment.PreviewFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (PreviewFragment.this.mVideoView.isPlaying()) {
                        if (PreviewFragment.this.mVideoView.canPause()) {
                            PreviewFragment.this.mVideoView.pause();
                        }
                        PreviewFragment.this.mPlayView.setVisibility(0);
                    }
                }
            });
            this.mPlayView.setVisibility(0);
            this.mPlayView.setOnClickListener(new View.OnClickListener() { // from class: com.cgfay.scan.fragment.PreviewFragment.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (PreviewFragment.this.mVideoView != null && !PreviewFragment.this.mVideoView.isPlaying()) {
                        PreviewFragment.this.mVideoView.start();
                        PreviewFragment.this.mPlayView.setVisibility(4);
                    }
                }
            });
        }
    }

    private void setupVideo(Uri uri) {
        this.mVideoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.cgfay.scan.fragment.PreviewFragment.3
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                PreviewFragment.this.mVideoView.seekTo(0);
            }
        });
        this.mVideoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.cgfay.scan.fragment.PreviewFragment.4
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                PreviewFragment.this.mVideoView.seekTo(0);
            }
        });
        this.mVideoView.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.cgfay.scan.fragment.PreviewFragment.5
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                PreviewFragment.this.mVideoView.stopPlayback();
                return false;
            }
        });
        this.mVideoView.setVideoURI(uri);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        VideoView videoView = this.mVideoView;
        if (videoView != null && !videoView.isPlaying()) {
            this.mVideoView.resume();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        VideoView videoView = this.mVideoView;
        if (videoView != null && videoView.canPause()) {
            this.mVideoView.pause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        VideoView videoView = this.mVideoView;
        if (videoView != null) {
            videoView.stopPlayback();
        }
    }
}
