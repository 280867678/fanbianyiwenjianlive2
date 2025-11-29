package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio;

import android.media.AudioManager;
import android.media.AudioManager.OnAudioFocusChangeListener;

public interface CZMediaPlayer$OnCZAudioFocusChangeListener {
    void audiofocus_gain(AudioManager audioManager, OnAudioFocusChangeListener onAudioFocusChangeListener);

    void audiofocus_loss(AudioManager audioManager, OnAudioFocusChangeListener onAudioFocusChangeListener);

    void audiofocus_loss_transient(AudioManager audioManager, OnAudioFocusChangeListener onAudioFocusChangeListener);

    void audiofocus_loss_transient_can_duck(AudioManager audioManager, OnAudioFocusChangeListener onAudioFocusChangeListener);
}
