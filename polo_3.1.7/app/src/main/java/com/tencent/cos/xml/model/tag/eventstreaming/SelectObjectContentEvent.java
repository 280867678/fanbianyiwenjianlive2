package com.tencent.cos.xml.model.tag.eventstreaming;

import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class SelectObjectContentEvent {

    /* loaded from: classes2.dex */
    public static class ContinuationEvent extends SelectObjectContentEvent {
        @Override // com.tencent.cos.xml.model.tag.eventstreaming.SelectObjectContentEvent
        public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
            return SelectObjectContentEvent.super.clone();
        }
    }

    /* loaded from: classes2.dex */
    public static class EndEvent extends SelectObjectContentEvent {
        @Override // com.tencent.cos.xml.model.tag.eventstreaming.SelectObjectContentEvent
        public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
            return SelectObjectContentEvent.super.clone();
        }
    }

    /* loaded from: classes2.dex */
    public static class ProgressEvent extends SelectObjectContentEvent {
        public Progress details;

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.SelectObjectContentEvent
        public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
            return SelectObjectContentEvent.super.clone();
        }

        public Progress getDetails() {
            return this.details;
        }

        public void setDetails(Progress progress) {
            this.details = progress;
        }

        public ProgressEvent withDetails(Progress progress) {
            setDetails(progress);
            return this;
        }
    }

    /* loaded from: classes2.dex */
    public static class RecordsEvent extends SelectObjectContentEvent {
        public ByteBuffer payload;

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.SelectObjectContentEvent
        public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
            return SelectObjectContentEvent.super.clone();
        }

        public ByteBuffer getPayload() {
            return this.payload;
        }

        public void setPayload(ByteBuffer byteBuffer) {
            this.payload = byteBuffer;
        }

        public RecordsEvent withPayload(ByteBuffer byteBuffer) {
            setPayload(byteBuffer);
            return this;
        }
    }

    /* loaded from: classes2.dex */
    public static class StatsEvent extends SelectObjectContentEvent {
        public Stats details;

        @Override // com.tencent.cos.xml.model.tag.eventstreaming.SelectObjectContentEvent
        public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
            return SelectObjectContentEvent.super.clone();
        }

        public Stats getDetails() {
            return this.details;
        }

        public void setDetails(Stats stats) {
            this.details = stats;
        }

        public StatsEvent withDetails(Stats stats) {
            setDetails(stats);
            return this;
        }
    }

    public SelectObjectContentEvent clone() {
        try {
            return (SelectObjectContentEvent) super.clone();
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }
}
