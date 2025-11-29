package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;

public final class AudioEntity$Builder extends Message$Builder<AudioEntity, AudioEntity$Builder> {
    public String audioKey;
    public Integer endFrame;
    public Integer startFrame;
    public Integer startTime;
    public Integer totalTime;

    public AudioEntity$Builder audioKey(String str) {
        this.audioKey = str;
        return this;
    }

    public AudioEntity$Builder startFrame(Integer num) {
        this.startFrame = num;
        return this;
    }

    public AudioEntity$Builder endFrame(Integer num) {
        this.endFrame = num;
        return this;
    }

    public AudioEntity$Builder startTime(Integer num) {
        this.startTime = num;
        return this;
    }

    public AudioEntity$Builder totalTime(Integer num) {
        this.totalTime = num;
        return this;
    }

    public AudioEntity build() {
        return new AudioEntity(this.audioKey, this.startFrame, this.endFrame, this.startTime, this.totalTime, super.buildUnknownFields());
    }
}
