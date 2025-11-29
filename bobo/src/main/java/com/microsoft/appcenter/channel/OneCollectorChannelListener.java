package com.microsoft.appcenter.channel;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.VisibleForTesting;
import com.microsoft.appcenter.channel.Channel;
import com.microsoft.appcenter.ingestion.Ingestion;
import com.microsoft.appcenter.ingestion.OneCollectorIngestion;
import com.microsoft.appcenter.ingestion.models.Log;
import com.microsoft.appcenter.ingestion.models.json.LogSerializer;
import com.microsoft.appcenter.ingestion.models.one.CommonSchemaLog;
import com.microsoft.appcenter.ingestion.models.one.SdkExtension;
import com.microsoft.appcenter.utils.AppCenterLog;
import com.microsoft.appcenter.utils.UUIDUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class OneCollectorChannelListener extends AbstractChannelListener {
    @VisibleForTesting
    static final String ONE_COLLECTOR_GROUP_NAME_SUFFIX = "/one";
    @VisibleForTesting
    static final int ONE_COLLECTOR_TRIGGER_COUNT = 50;
    @VisibleForTesting
    static final long ONE_COLLECTOR_TRIGGER_INTERVAL = 3000;
    @VisibleForTesting
    static final int ONE_COLLECTOR_TRIGGER_MAX_PARALLEL_REQUESTS = 2;
    private final Channel mChannel;
    private final Map<String, EpochAndSeq> mEpochsAndSeqsByIKey = new HashMap();
    private final Ingestion mIngestion;
    private final UUID mInstallId;
    private final LogSerializer mLogSerializer;

    public OneCollectorChannelListener(@NonNull Context context, @NonNull Channel channel, @NonNull LogSerializer logSerializer, @NonNull UUID uuid) {
        this.mChannel = channel;
        this.mLogSerializer = logSerializer;
        this.mInstallId = uuid;
        this.mIngestion = new OneCollectorIngestion(context, this.mLogSerializer);
    }

    @Override // com.microsoft.appcenter.channel.Channel.Listener, com.microsoft.appcenter.channel.AbstractChannelListener
    public void onGroupAdded(@NonNull String str, Channel.GroupListener groupListener) {
        if (!isOneCollectorGroup(str)) {
            this.mChannel.addGroup(getOneCollectorGroupName(str), 50, ONE_COLLECTOR_TRIGGER_INTERVAL, 2, this.mIngestion, groupListener);
        }
    }

    @Override // com.microsoft.appcenter.channel.Channel.Listener, com.microsoft.appcenter.channel.AbstractChannelListener
    public void onGroupRemoved(@NonNull String str) {
        if (!isOneCollectorGroup(str)) {
            this.mChannel.removeGroup(getOneCollectorGroupName(str));
        }
    }

    @Override // com.microsoft.appcenter.channel.Channel.Listener, com.microsoft.appcenter.channel.AbstractChannelListener
    public void onPreparedLog(@NonNull Log log, @NonNull String str, int i) {
        if (isOneCollectorCompatible(log)) {
            try {
                Collection<CommonSchemaLog> commonSchemaLog = this.mLogSerializer.toCommonSchemaLog(log);
                for (CommonSchemaLog commonSchemaLog2 : commonSchemaLog) {
                    commonSchemaLog2.setFlags(Long.valueOf((long) i));
                    EpochAndSeq epochAndSeq = this.mEpochsAndSeqsByIKey.get(commonSchemaLog2.getIKey());
                    if (epochAndSeq == null) {
                        epochAndSeq = new EpochAndSeq(UUIDUtils.randomUUID().toString());
                        this.mEpochsAndSeqsByIKey.put(commonSchemaLog2.getIKey(), epochAndSeq);
                    }
                    SdkExtension sdk = commonSchemaLog2.getExt().getSdk();
                    sdk.setEpoch(epochAndSeq.epoch);
                    long j = epochAndSeq.seq + 1;
                    epochAndSeq.seq = j;
                    sdk.setSeq(Long.valueOf(j));
                    sdk.setInstallId(this.mInstallId);
                }
                String oneCollectorGroupName = getOneCollectorGroupName(str);
                for (CommonSchemaLog commonSchemaLog3 : commonSchemaLog) {
                    this.mChannel.enqueue(commonSchemaLog3, oneCollectorGroupName, i);
                }
            } catch (IllegalArgumentException e) {
                AppCenterLog.error("AppCenter", "Cannot send a log to one collector: " + e.getMessage());
            }
        }
    }

    @Override // com.microsoft.appcenter.channel.Channel.Listener, com.microsoft.appcenter.channel.AbstractChannelListener
    public boolean shouldFilter(@NonNull Log log) {
        return isOneCollectorCompatible(log);
    }

    private static String getOneCollectorGroupName(@NonNull String str) {
        return str + ONE_COLLECTOR_GROUP_NAME_SUFFIX;
    }

    @Override // com.microsoft.appcenter.channel.Channel.Listener, com.microsoft.appcenter.channel.AbstractChannelListener
    public void onClear(@NonNull String str) {
        if (!isOneCollectorGroup(str)) {
            this.mChannel.clear(getOneCollectorGroupName(str));
        }
    }

    @Override // com.microsoft.appcenter.channel.Channel.Listener, com.microsoft.appcenter.channel.AbstractChannelListener
    public void onPaused(@NonNull String str, String str2) {
        if (!isOneCollectorGroup(str)) {
            this.mChannel.pauseGroup(getOneCollectorGroupName(str), str2);
        }
    }

    @Override // com.microsoft.appcenter.channel.Channel.Listener, com.microsoft.appcenter.channel.AbstractChannelListener
    public void onResumed(@NonNull String str, String str2) {
        if (!isOneCollectorGroup(str)) {
            this.mChannel.resumeGroup(getOneCollectorGroupName(str), str2);
        }
    }

    private static boolean isOneCollectorGroup(@NonNull String str) {
        return str.endsWith(ONE_COLLECTOR_GROUP_NAME_SUFFIX);
    }

    private static boolean isOneCollectorCompatible(@NonNull Log log) {
        return !(log instanceof CommonSchemaLog) && !log.getTransmissionTargetTokens().isEmpty();
    }

    @Override // com.microsoft.appcenter.channel.Channel.Listener, com.microsoft.appcenter.channel.AbstractChannelListener
    public void onGloballyEnabled(boolean z) {
        if (!z) {
            this.mEpochsAndSeqsByIKey.clear();
        }
    }

    private static class EpochAndSeq {
        final String epoch;
        long seq;

        EpochAndSeq(String str) {
            this.epoch = str;
        }
    }
}
