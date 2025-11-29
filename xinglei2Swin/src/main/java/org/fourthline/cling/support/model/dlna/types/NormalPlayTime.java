package org.fourthline.cling.support.model.dlna.types;

import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.fourthline.cling.model.types.InvalidValueException;

public class NormalPlayTime {
    static final Pattern pattern = Pattern.compile("^(\\d+):(\\d{1,2}):(\\d{1,2})(\\.(\\d{1,3}))?|(\\d+)(\\.(\\d{1,3}))?$", 2);
    private long milliseconds;

    /* renamed from: org.fourthline.cling.support.model.dlna.types.NormalPlayTime$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$fourthline$cling$support$model$dlna$types$NormalPlayTime$Format = new int[Format.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = org.fourthline.cling.support.model.dlna.types.NormalPlayTime.Format.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$org$fourthline$cling$support$model$dlna$types$NormalPlayTime$Format = r0;
            r0 = $SwitchMap$org$fourthline$cling$support$model$dlna$types$NormalPlayTime$Format;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = org.fourthline.cling.support.model.dlna.types.NormalPlayTime.Format.TIME;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.dlna.types.NormalPlayTime.1.<clinit>():void");
        }
    }

    public enum Format {
        SECONDS,
        TIME
    }

    public NormalPlayTime(long j) {
        if (j >= 0) {
            this.milliseconds = j;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid parameter milliseconds: ");
        stringBuilder.append(j);
        throw new InvalidValueException(stringBuilder.toString());
    }

    public NormalPlayTime(long j, long j2, long j3, long j4) throws InvalidValueException {
        StringBuilder stringBuilder;
        if (j < 0) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid parameter hours: ");
            stringBuilder.append(j);
            throw new InvalidValueException(stringBuilder.toString());
        } else if (j2 < 0 || j2 > 59) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid parameter minutes: ");
            stringBuilder.append(j);
            throw new InvalidValueException(stringBuilder.toString());
        } else if (j3 < 0 || j3 > 59) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid parameter seconds: ");
            stringBuilder.append(j);
            throw new InvalidValueException(stringBuilder.toString());
        } else if (j4 < 0 || j4 > 999) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Invalid parameter milliseconds: ");
            stringBuilder2.append(j4);
            throw new InvalidValueException(stringBuilder2.toString());
        } else {
            this.milliseconds = (((((j * 60) * 60) + (j2 * 60)) + j3) * 1000) + j4;
        }
    }

    public long getMilliseconds() {
        return this.milliseconds;
    }

    public void setMilliseconds(long j) {
        if (j >= 0) {
            this.milliseconds = j;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid parameter milliseconds: ");
        stringBuilder.append(j);
        throw new InvalidValueException(stringBuilder.toString());
    }

    public String getString() {
        return getString(Format.SECONDS);
    }

    public String getString(Format format) {
        long toSeconds = TimeUnit.MILLISECONDS.toSeconds(this.milliseconds);
        long j = this.milliseconds % 1000;
        if (AnonymousClass1.$SwitchMap$org$fourthline$cling$support$model$dlna$types$NormalPlayTime$Format[format.ordinal()] != 1) {
            return String.format(Locale.ROOT, "%d.%03d", new Object[]{Long.valueOf(toSeconds), Long.valueOf(j)});
        }
        toSeconds = TimeUnit.MILLISECONDS.toSeconds(this.milliseconds) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(this.milliseconds));
        long toHours = TimeUnit.MILLISECONDS.toHours(this.milliseconds);
        long toMinutes = TimeUnit.MILLISECONDS.toMinutes(this.milliseconds) - TimeUnit.HOURS.toMinutes(TimeUnit.MILLISECONDS.toHours(this.milliseconds));
        return String.format(Locale.ROOT, "%d:%02d:%02d.%03d", new Object[]{Long.valueOf(toHours), Long.valueOf(toMinutes), Long.valueOf(toSeconds), Long.valueOf(j)});
    }

    public static org.fourthline.cling.support.model.dlna.types.NormalPlayTime valueOf(java.lang.String r15) throws org.fourthline.cling.model.types.InvalidValueException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = pattern;
        r0 = r0.matcher(r15);
        r1 = r0.matches();
        if (r1 == 0) goto L_0x0082;
    L_0x000c:
        r1 = 1;
        r2 = r0.group(r1);	 Catch:{ NumberFormatException -> 0x0082 }
        r3 = 4621819117588971520; // 0x4024000000000000 float:0.0 double:10.0;	 Catch:{ NumberFormatException -> 0x0082 }
        r5 = 3;	 Catch:{ NumberFormatException -> 0x0082 }
        if (r2 == 0) goto L_0x0052;	 Catch:{ NumberFormatException -> 0x0082 }
    L_0x0016:
        r2 = 5;	 Catch:{ NumberFormatException -> 0x0082 }
        r6 = r0.group(r2);	 Catch:{ NumberFormatException -> 0x0082 }
        r6 = r6.length();	 Catch:{ NumberFormatException -> 0x0082 }
        r6 = 3 - r6;	 Catch:{ NumberFormatException -> 0x0082 }
        r6 = (double) r6;	 Catch:{ NumberFormatException -> 0x0082 }
        r3 = java.lang.Math.pow(r3, r6);	 Catch:{ NumberFormatException -> 0x0082 }
        r3 = (int) r3;	 Catch:{ NumberFormatException -> 0x0082 }
        r4 = new org.fourthline.cling.support.model.dlna.types.NormalPlayTime;	 Catch:{ NumberFormatException -> 0x0082 }
        r1 = r0.group(r1);	 Catch:{ NumberFormatException -> 0x0082 }
        r7 = java.lang.Long.parseLong(r1);	 Catch:{ NumberFormatException -> 0x0082 }
        r1 = 2;	 Catch:{ NumberFormatException -> 0x0082 }
        r1 = r0.group(r1);	 Catch:{ NumberFormatException -> 0x0082 }
        r9 = java.lang.Long.parseLong(r1);	 Catch:{ NumberFormatException -> 0x0082 }
        r1 = r0.group(r5);	 Catch:{ NumberFormatException -> 0x0082 }
        r11 = java.lang.Long.parseLong(r1);	 Catch:{ NumberFormatException -> 0x0082 }
        r0 = r0.group(r2);	 Catch:{ NumberFormatException -> 0x0082 }
        r0 = java.lang.Long.parseLong(r0);	 Catch:{ NumberFormatException -> 0x0082 }
        r2 = (long) r3;	 Catch:{ NumberFormatException -> 0x0082 }
        r13 = r0 * r2;	 Catch:{ NumberFormatException -> 0x0082 }
        r6 = r4;	 Catch:{ NumberFormatException -> 0x0082 }
        r6.<init>(r7, r9, r11, r13);	 Catch:{ NumberFormatException -> 0x0082 }
        return r4;	 Catch:{ NumberFormatException -> 0x0082 }
    L_0x0052:
        r1 = 8;	 Catch:{ NumberFormatException -> 0x0082 }
        r2 = r0.group(r1);	 Catch:{ NumberFormatException -> 0x0082 }
        r2 = r2.length();	 Catch:{ NumberFormatException -> 0x0082 }
        r5 = r5 - r2;	 Catch:{ NumberFormatException -> 0x0082 }
        r5 = (double) r5;	 Catch:{ NumberFormatException -> 0x0082 }
        r2 = java.lang.Math.pow(r3, r5);	 Catch:{ NumberFormatException -> 0x0082 }
        r2 = (int) r2;	 Catch:{ NumberFormatException -> 0x0082 }
        r3 = new org.fourthline.cling.support.model.dlna.types.NormalPlayTime;	 Catch:{ NumberFormatException -> 0x0082 }
        r4 = 6;	 Catch:{ NumberFormatException -> 0x0082 }
        r4 = r0.group(r4);	 Catch:{ NumberFormatException -> 0x0082 }
        r4 = java.lang.Long.parseLong(r4);	 Catch:{ NumberFormatException -> 0x0082 }
        r6 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;	 Catch:{ NumberFormatException -> 0x0082 }
        r4 = r4 * r6;	 Catch:{ NumberFormatException -> 0x0082 }
        r0 = r0.group(r1);	 Catch:{ NumberFormatException -> 0x0082 }
        r0 = java.lang.Long.parseLong(r0);	 Catch:{ NumberFormatException -> 0x0082 }
        r6 = (long) r2;	 Catch:{ NumberFormatException -> 0x0082 }
        r0 = r0 * r6;	 Catch:{ NumberFormatException -> 0x0082 }
        r4 = r4 + r0;	 Catch:{ NumberFormatException -> 0x0082 }
        r3.<init>(r4);	 Catch:{ NumberFormatException -> 0x0082 }
        return r3;
    L_0x0082:
        r0 = new org.fourthline.cling.model.types.InvalidValueException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Can't parse NormalPlayTime: ";
        r1.append(r2);
        r1.append(r15);
        r15 = r1.toString();
        r0.<init>(r15);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.dlna.types.NormalPlayTime.valueOf(java.lang.String):org.fourthline.cling.support.model.dlna.types.NormalPlayTime");
    }
}
