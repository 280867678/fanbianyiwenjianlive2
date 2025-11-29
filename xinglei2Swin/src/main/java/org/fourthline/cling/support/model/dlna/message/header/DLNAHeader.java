package org.fourthline.cling.support.model.dlna.message.header;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;
import org.fourthline.cling.model.message.header.UpnpHeader;

public abstract class DLNAHeader<T> extends UpnpHeader<T> {
    private static final Logger log = Logger.getLogger(DLNAHeader.class.getName());

    public enum Type {
        TimeSeekRange("TimeSeekRange.dlna.org", r0),
        XSeekRange("X-Seek-Range", r0),
        PlaySpeed("PlaySpeed.dlna.org", PlaySpeedHeader.class),
        AvailableSeekRange("availableSeekRange.dlna.org", AvailableSeekRangeHeader.class),
        GetAvailableSeekRange("getAvailableSeekRange.dlna.org", GetAvailableSeekRangeHeader.class),
        GetContentFeatures("getcontentFeatures.dlna.org", GetContentFeaturesHeader.class),
        ContentFeatures("contentFeatures.dlna.org", ContentFeaturesHeader.class),
        TransferMode("transferMode.dlna.org", TransferModeHeader.class),
        FriendlyName("friendlyName.dlna.org", FriendlyNameHeader.class),
        PeerManager("peerManager.dlna.org", PeerManagerHeader.class),
        AvailableRange("Available-Range.dlna.org", AvailableRangeHeader.class),
        SCID("scid.dlna.org", SCIDHeader.class),
        RealTimeInfo("realTimeInfo.dlna.org", RealTimeInfoHeader.class),
        ScmsFlag("scmsFlag.dlna.org", ScmsFlagHeader.class),
        WCT("WCT.dlna.org", WCTHeader.class),
        MaxPrate("Max-Prate.dlna.org", MaxPrateHeader.class),
        EventType("Event-Type.dlna.org", EventTypeHeader.class),
        Supported("Supported", SupportedHeader.class),
        BufferInfo("Buffer-Info.dlna.org", BufferInfoHeader.class),
        RTPH264DeInterleaving("rtp-h264-deint-buf-cap.dlna.org", r1),
        RTPAACDeInterleaving("rtp-aac-deint-buf-cap.dlna.org", r1),
        RTPAMRDeInterleaving("rtp-amr-deint-buf-cap.dlna.org", r1),
        RTPAMRWBPlusDeInterleaving("rtp-amrwbplus-deint-buf-cap.dlna.org", r1),
        PRAGMA("PRAGMA", PragmaHeader.class);
        
        private static Map<String, Type> byName;
        private Class<? extends DLNAHeader>[] headerTypes;
        private String httpName;

        static {
            byName = new HashMap<String, Type>() {
                {
                    for (Type type : Type.values()) {
                        put(type.getHttpName(), type);
                    }
                }
            };
        }

        @SafeVarargs
        private Type(String str, Class<? extends DLNAHeader>... clsArr) {
            this.httpName = str;
            this.headerTypes = clsArr;
        }

        public String getHttpName() {
            return this.httpName;
        }

        public Class<? extends DLNAHeader>[] getHeaderTypes() {
            return this.headerTypes;
        }

        public boolean isValidHeaderType(Class<? extends DLNAHeader> cls) {
            for (Class isAssignableFrom : getHeaderTypes()) {
                if (isAssignableFrom.isAssignableFrom(cls)) {
                    return true;
                }
            }
            return false;
        }

        public static Type getByHttpName(String str) {
            return str == null ? null : (Type) byName.get(str);
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.fourthline.cling.support.model.dlna.message.header.DLNAHeader newInstance(org.fourthline.cling.support.model.dlna.message.header.DLNAHeader.Type r7, java.lang.String r8) {
        /*
        r0 = 0;
        r1 = 0;
        r2 = r0;
    L_0x0003:
        r3 = r7.getHeaderTypes();
        r3 = r3.length;
        if (r1 >= r3) goto L_0x009f;
    L_0x000a:
        if (r2 != 0) goto L_0x009f;
    L_0x000c:
        r3 = r7.getHeaderTypes();
        r3 = r3[r1];
        r4 = log;	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r5 = new java.lang.StringBuilder;	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r5.<init>();	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r6 = "Trying to parse '";
        r5.append(r6);	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r5.append(r7);	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r6 = "' with class: ";
        r5.append(r6);	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r6 = r3.getSimpleName();	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r5.append(r6);	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r5 = r5.toString();	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r4.finest(r5);	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r4 = r3.newInstance();	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        r4 = (org.fourthline.cling.support.model.dlna.message.header.DLNAHeader) r4;	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0046 }
        if (r8 == 0) goto L_0x0044;
    L_0x003c:
        r4.setString(r8);	 Catch:{ InvalidHeaderException -> 0x0073, Exception -> 0x0040 }
        goto L_0x0044;
    L_0x0040:
        r2 = move-exception;
        r3 = r2;
        r2 = r4;
        goto L_0x0047;
    L_0x0044:
        r2 = r4;
        goto L_0x009b;
    L_0x0046:
        r3 = move-exception;
    L_0x0047:
        r4 = log;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = "Error instantiating header of type '";
        r5.append(r6);
        r5.append(r7);
        r6 = "' with value: ";
        r5.append(r6);
        r5.append(r8);
        r5 = r5.toString();
        r4.severe(r5);
        r4 = log;
        r5 = java.util.logging.Level.SEVERE;
        r3 = org.seamless.util.Exceptions.unwrap(r3);
        r6 = "Exception root cause: ";
        r4.log(r5, r6, r3);
        goto L_0x009b;
    L_0x0073:
        r2 = move-exception;
        r4 = log;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = "Invalid header value for tested type: ";
        r5.append(r6);
        r3 = r3.getSimpleName();
        r5.append(r3);
        r3 = " - ";
        r5.append(r3);
        r2 = r2.getMessage();
        r5.append(r2);
        r2 = r5.toString();
        r4.finest(r2);
        r2 = r0;
    L_0x009b:
        r1 = r1 + 1;
        goto L_0x0003;
    L_0x009f:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.dlna.message.header.DLNAHeader.newInstance(org.fourthline.cling.support.model.dlna.message.header.DLNAHeader$Type, java.lang.String):org.fourthline.cling.support.model.dlna.message.header.DLNAHeader");
    }
}
