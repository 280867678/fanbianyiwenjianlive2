package org.bouncycastle.crypto.engines;

import com.facebook.stetho.dumpapp.Framer;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import okio.Utf8;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.math.ec.Tnaf;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;
import org.eclipse.jetty.http.HttpTokens;

/* loaded from: classes3.dex */
public class DSTU7624Engine implements BlockCipher {
    private static final int ROUNDS_128 = 10;
    private static final int ROUNDS_256 = 14;
    private static final int ROUNDS_512 = 18;
    private static final byte[] S0 = {-88, 67, Framer.STDIN_REQUEST_FRAME_PREFIX, 6, 107, 117, 108, 89, 113, -33, -121, -107, 23, -16, -40, 9, 109, -13, 29, -53, -55, 77, 44, -81, 121, -32, -105, -3, 111, TarConstants.LF_GNUTYPE_LONGLINK, 69, 57, 62, -35, -93, 79, -76, -74, -102, 14, 31, -65, 21, -31, 73, -46, -109, -58, -110, 114, -98, 97, -47, 99, -6, -18, -12, 25, -43, -83, TarConstants.LF_PAX_EXTENDED_HEADER_UC, -92, -69, -95, -36, -14, -125, TarConstants.LF_CONTIG, 66, -28, 122, 50, -100, -52, -85, 74, -113, 110, 4, 39, 46, -25, -30, 90, -106, 22, 35, 43, -62, 101, 102, 15, PSSSigner.TRAILER_IMPLICIT, -87, 71, 65, TarConstants.LF_BLK, 72, -4, -73, 106, -120, -91, TarConstants.LF_GNUTYPE_SPARSE, -122, -7, 91, -37, 56, 123, -61, 30, 34, TarConstants.LF_CHR, 36, 40, TarConstants.LF_FIFO, -57, -78, HttpTokens.SEMI_COLON, -114, 119, -70, -11, 20, -97, 8, 85, -101, TarConstants.LF_GNUTYPE_LONGNAME, -2, 96, 92, -38, 24, 70, -51, 125, Framer.ENTER_FRAME_PREFIX, -80, Utf8.REPLACEMENT_BYTE, 27, -119, -1, -21, -124, 105, HttpTokens.COLON, -99, -41, -45, 112, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, 64, -75, -34, 93, TarConstants.LF_NORMAL, -111, -79, 120, 17, 1, -27, 0, 104, -104, -96, -59, 2, -90, 116, Framer.STDIN_FRAME_PREFIX, 11, -94, 118, -77, -66, -50, -67, -82, -23, -118, 49, 28, -20, -15, -103, -108, -86, -10, 38, 47, -17, -24, -116, TarConstants.LF_DIR, 3, -44, ByteCompanionObject.MAX_VALUE, -5, 5, -63, 94, -112, HttpTokens.SPACE, 61, -126, -9, -22, 10, HttpTokens.CARRIAGE_RETURN, 126, -8, 80, 26, -60, 7, 87, -72, 60, 98, -29, -56, -84, 82, 100, Tnaf.POW_2_WIDTH, -48, -39, 19, 12, 18, 41, 81, -71, -49, -42, 115, -115, -127, 84, -64, -19, 78, 68, -89, 42, -123, 37, -26, -54, 124, -117, 86, ByteCompanionObject.MIN_VALUE};
    private static final byte[] S1 = {-50, -69, -21, -110, -22, -53, 19, -63, -23, HttpTokens.COLON, -42, -78, -46, -112, 23, -8, 66, 21, 86, -76, 101, 28, -120, 67, -59, 92, TarConstants.LF_FIFO, -70, -11, 87, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, -115, 49, -10, 100, TarConstants.LF_PAX_EXTENDED_HEADER_UC, -98, -12, 34, -86, 117, 15, 2, -79, -33, 109, 115, 77, 124, 38, 46, -9, 8, 93, 68, 62, -97, 20, -56, -82, 84, Tnaf.POW_2_WIDTH, -40, PSSSigner.TRAILER_IMPLICIT, 26, 107, 105, -13, -67, TarConstants.LF_CHR, -85, -6, -47, -101, 104, 78, 22, -107, -111, -18, TarConstants.LF_GNUTYPE_LONGNAME, 99, -114, 91, -52, 60, 25, -95, -127, 73, 123, -39, 111, TarConstants.LF_CONTIG, 96, -54, -25, 43, 72, -3, -106, 69, -4, 65, 18, HttpTokens.CARRIAGE_RETURN, 121, -27, -119, -116, -29, HttpTokens.SPACE, TarConstants.LF_NORMAL, -36, -73, 108, 74, -75, Utf8.REPLACEMENT_BYTE, -105, -44, 98, Framer.STDIN_FRAME_PREFIX, 6, -92, -91, -125, Framer.STDIN_REQUEST_FRAME_PREFIX, 42, -38, -55, 0, 126, -94, 85, -65, 17, -43, -100, -49, 14, 10, 61, 81, 125, -109, 27, -2, -60, 71, 9, -122, 11, -113, -99, 106, 7, -71, -80, -104, 24, 50, 113, TarConstants.LF_GNUTYPE_LONGLINK, -17, HttpTokens.SEMI_COLON, 112, -96, -28, 64, -1, -61, -87, -26, 120, -7, -117, 70, ByteCompanionObject.MIN_VALUE, 30, 56, -31, -72, -88, -32, 12, 35, 118, 29, 37, 36, 5, -15, 110, -108, 40, -102, -124, -24, -93, 79, 119, -45, -123, -30, 82, -14, -126, 80, 122, 47, 116, TarConstants.LF_GNUTYPE_SPARSE, -77, 97, -81, 57, TarConstants.LF_DIR, -34, -51, 31, -103, -84, -83, 114, 44, -35, -48, -121, -66, 94, -90, -20, 4, -58, 3, TarConstants.LF_BLK, -5, -37, 89, -74, -62, 1, -16, 90, -19, -89, 102, Framer.ENTER_FRAME_PREFIX, ByteCompanionObject.MAX_VALUE, -118, 39, -57, -64, 41, -41};
    private static final byte[] S2 = {-109, -39, -102, -75, -104, 34, 69, -4, -70, 106, -33, 2, -97, -36, 81, 89, 74, 23, 43, -62, -108, -12, -69, -93, 98, -28, 113, -44, -51, 112, 22, -31, 73, 60, -64, -40, 92, -101, -83, -123, TarConstants.LF_GNUTYPE_SPARSE, -95, 122, -56, Framer.STDIN_FRAME_PREFIX, -32, -47, 114, -90, 44, -60, -29, 118, 120, -73, -76, 9, HttpTokens.SEMI_COLON, 14, 65, TarConstants.LF_GNUTYPE_LONGNAME, -34, -78, -112, 37, -91, -41, 3, 17, 0, -61, 46, -110, -17, 78, 18, -99, 125, -53, TarConstants.LF_DIR, Tnaf.POW_2_WIDTH, -43, 79, -98, 77, -87, 85, -58, -48, 123, 24, -105, -45, TarConstants.LF_FIFO, -26, 72, 86, -127, -113, 119, -52, -100, -71, -30, -84, -72, 47, 21, -92, 124, -38, 56, 30, 11, 5, -42, 20, 110, 108, 126, 102, -3, -79, -27, 96, -81, 94, TarConstants.LF_CHR, -121, -55, -16, 93, 109, Utf8.REPLACEMENT_BYTE, -120, -115, -57, -9, 29, -23, -20, -19, ByteCompanionObject.MIN_VALUE, 41, 39, -49, -103, -88, 80, 15, TarConstants.LF_CONTIG, 36, 40, TarConstants.LF_NORMAL, -107, -46, 62, 91, 64, -125, -77, 105, 87, 31, 7, 28, -118, PSSSigner.TRAILER_IMPLICIT, HttpTokens.SPACE, -21, -50, -114, -85, -18, 49, -94, 115, -7, -54, HttpTokens.COLON, 26, -5, HttpTokens.CARRIAGE_RETURN, -63, -2, -6, -14, 111, -67, -106, -35, 67, 82, -74, 8, -13, -82, -66, 25, -119, 50, 38, -80, -22, TarConstants.LF_GNUTYPE_LONGLINK, 100, -124, -126, 107, -11, 121, -65, 1, Framer.STDIN_REQUEST_FRAME_PREFIX, 117, 99, 27, 35, 61, 104, 42, 101, -24, -111, -10, -1, 19, TarConstants.LF_PAX_EXTENDED_HEADER_UC, -15, 71, 10, ByteCompanionObject.MAX_VALUE, -59, -89, -25, 97, 90, 6, 70, 68, 66, 4, -96, -37, 57, -122, 84, -86, -116, TarConstants.LF_BLK, Framer.ENTER_FRAME_PREFIX, -117, -8, 12, 116, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER};
    private static final byte[] S3 = {104, -115, -54, 77, 115, TarConstants.LF_GNUTYPE_LONGLINK, 78, 42, -44, 82, 38, -77, 84, 30, 25, 31, 34, 3, 70, 61, Framer.STDIN_FRAME_PREFIX, 74, TarConstants.LF_GNUTYPE_SPARSE, -125, 19, -118, -73, -43, 37, 121, -11, -67, TarConstants.LF_PAX_EXTENDED_HEADER_UC, 47, HttpTokens.CARRIAGE_RETURN, 2, -19, 81, -98, 17, -14, 62, 85, 94, -47, 22, 60, 102, 112, 93, -13, 69, 64, -52, -24, -108, 86, 8, -50, 26, HttpTokens.COLON, -46, -31, -33, -75, 56, 110, 14, -27, -12, -7, -122, -23, 79, -42, -123, 35, -49, 50, -103, 49, 20, -82, -18, -56, 72, -45, TarConstants.LF_NORMAL, -95, -110, 65, -79, 24, -60, 44, 113, 114, 68, 21, -3, TarConstants.LF_CONTIG, -66, Framer.STDIN_REQUEST_FRAME_PREFIX, -86, -101, -120, -40, -85, -119, -100, -6, 96, -22, PSSSigner.TRAILER_IMPLICIT, 98, 12, 36, -90, -88, -20, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, HttpTokens.SPACE, -37, 124, 40, -35, -84, 91, TarConstants.LF_BLK, 126, Tnaf.POW_2_WIDTH, -15, 123, -113, 99, -96, 5, -102, 67, 119, Framer.ENTER_FRAME_PREFIX, -65, 39, 9, -61, -97, -74, -41, 41, -62, -21, -64, -92, -117, -116, 29, -5, -1, -63, -78, -105, 46, -8, 101, -10, 117, 7, 4, 73, TarConstants.LF_CHR, -28, -39, -71, -48, 66, -57, 108, -112, 0, -114, 111, 80, 1, -59, -38, 71, Utf8.REPLACEMENT_BYTE, -51, 105, -94, -30, 122, -89, -58, -109, 15, 10, 6, -26, 43, -106, -93, 28, -81, 106, 18, -124, 57, -25, -80, -126, -9, -2, -99, -121, 92, -127, TarConstants.LF_DIR, -34, -76, -91, -4, ByteCompanionObject.MIN_VALUE, -17, -53, -69, 107, 118, -70, 90, 125, 120, 11, -107, -29, -83, 116, -104, HttpTokens.SEMI_COLON, TarConstants.LF_FIFO, 100, 109, -36, -16, 89, -87, TarConstants.LF_GNUTYPE_LONGNAME, 23, ByteCompanionObject.MAX_VALUE, -111, -72, -55, 87, 27, -32, 97};
    private static final byte[] T0 = {-92, -94, -87, -59, 78, -55, 3, -39, 126, 15, -46, -83, -25, -45, 39, 91, -29, -95, -24, -26, 124, 42, 85, 12, -122, 57, -41, -115, -72, 18, 111, 40, -51, -118, 112, 86, 114, -7, -65, 79, 115, -23, -9, 87, 22, -84, 80, -64, -99, -73, 71, 113, 96, -60, 116, 67, 108, 31, -109, 119, -36, -50, HttpTokens.SPACE, -116, -103, Framer.STDIN_REQUEST_FRAME_PREFIX, 68, 1, -11, 30, -121, 94, 97, 44, TarConstants.LF_GNUTYPE_LONGLINK, 29, -127, 21, -12, 35, -42, -22, -31, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, -15, ByteCompanionObject.MAX_VALUE, -2, -38, 60, 7, TarConstants.LF_GNUTYPE_SPARSE, 106, -124, -100, -53, 2, -125, TarConstants.LF_CHR, -35, TarConstants.LF_DIR, -30, 89, 90, -104, -91, -110, 100, 4, 6, Tnaf.POW_2_WIDTH, 77, 28, -105, 8, 49, -18, -85, 5, -81, 121, -96, 24, 70, 109, -4, -119, -44, -57, -1, -16, -49, 66, -111, -8, 104, 10, 101, -114, -74, -3, -61, -17, 120, TarConstants.LF_GNUTYPE_LONGNAME, -52, -98, TarConstants.LF_NORMAL, 46, PSSSigner.TRAILER_IMPLICIT, 11, 84, 26, -90, -69, 38, ByteCompanionObject.MIN_VALUE, 72, -108, 50, 125, -89, Utf8.REPLACEMENT_BYTE, -82, 34, 61, 102, -86, -10, 0, 93, -67, 74, -32, HttpTokens.SEMI_COLON, -76, 23, -117, -97, 118, -80, 36, -102, 37, 99, -37, -21, 122, 62, 92, -77, -79, 41, -14, -54, TarConstants.LF_PAX_EXTENDED_HEADER_UC, 110, -40, -88, 47, 117, -33, 20, -5, 19, 73, -120, -78, -20, -28, TarConstants.LF_BLK, Framer.STDIN_FRAME_PREFIX, -106, -58, HttpTokens.COLON, -19, -107, 14, -27, -123, 107, 64, Framer.ENTER_FRAME_PREFIX, -101, 9, 25, 43, 82, -34, 69, -93, -6, 81, -62, -75, -47, -112, -71, -13, TarConstants.LF_CONTIG, -63, HttpTokens.CARRIAGE_RETURN, -70, 65, 17, 56, 123, -66, -48, -43, 105, TarConstants.LF_FIFO, -56, 98, 27, -126, -113};
    private static final byte[] T1 = {-125, -14, 42, -21, -23, -65, 123, -100, TarConstants.LF_BLK, -106, -115, -104, -71, 105, -116, 41, 61, -120, 104, 6, 57, 17, TarConstants.LF_GNUTYPE_LONGNAME, 14, -96, 86, 64, -110, 21, PSSSigner.TRAILER_IMPLICIT, -77, -36, 111, -8, 38, -70, -66, -67, 49, -5, -61, -2, ByteCompanionObject.MIN_VALUE, 97, -31, 122, 50, -46, 112, HttpTokens.SPACE, -95, 69, -20, -39, 26, 93, -76, -40, 9, -91, 85, -114, TarConstants.LF_CONTIG, 118, -87, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, Tnaf.POW_2_WIDTH, 23, TarConstants.LF_FIFO, 101, -79, -107, 98, 89, 116, -93, 80, 47, TarConstants.LF_GNUTYPE_LONGLINK, -56, -48, -113, -51, -44, 60, -122, 18, 29, 35, -17, -12, TarConstants.LF_GNUTYPE_SPARSE, 25, TarConstants.LF_DIR, -26, ByteCompanionObject.MAX_VALUE, 94, -42, 121, 81, 34, 20, -9, 30, 74, 66, -101, 65, 115, Framer.STDIN_FRAME_PREFIX, -63, 92, -90, -94, -32, 46, -45, 40, -69, -55, -82, 106, -47, 90, TarConstants.LF_NORMAL, -112, -124, -7, -78, TarConstants.LF_PAX_EXTENDED_HEADER_UC, -49, 126, -59, -53, -105, -28, 22, 108, -6, -80, 109, 31, 82, -103, HttpTokens.CARRIAGE_RETURN, 78, 3, -111, -62, 77, 100, 119, -97, -35, -60, 73, -118, -102, 36, 56, -89, 87, -123, -57, 124, 125, -25, -10, -73, -84, 39, 70, -34, -33, HttpTokens.SEMI_COLON, -41, -98, 43, 11, -43, 19, 117, -16, 114, -74, -99, 27, 1, Utf8.REPLACEMENT_BYTE, 68, -27, -121, -3, 7, -15, -85, -108, 24, -22, -4, HttpTokens.COLON, -126, Framer.STDIN_REQUEST_FRAME_PREFIX, 5, 84, -37, 0, -117, -29, 72, 12, -54, 120, -119, 10, -1, 62, 91, -127, -18, 113, -30, -38, 44, -72, -75, -52, 110, -88, 107, -83, 96, -58, 8, 4, 2, -24, -11, 79, -92, -13, -64, -50, 67, 37, 28, Framer.ENTER_FRAME_PREFIX, TarConstants.LF_CHR, 15, -81, 71, -19, 102, 99, -109, -86};
    private static final byte[] T2 = {69, -44, 11, 67, -15, 114, -19, -92, -62, 56, -26, 113, -3, -74, HttpTokens.COLON, -107, 80, 68, TarConstants.LF_GNUTYPE_LONGLINK, -30, 116, 107, 30, 17, 90, -58, -76, -40, -91, -118, 112, -93, -88, -6, 5, -39, -105, 64, -55, -112, -104, -113, -36, 18, 49, 44, 71, 106, -103, -82, -56, ByteCompanionObject.MAX_VALUE, -7, 79, 93, -106, 111, -12, -77, 57, Framer.ENTER_FRAME_PREFIX, -38, -100, -123, -98, HttpTokens.SEMI_COLON, -16, -65, -17, 6, -18, -27, Framer.STDIN_REQUEST_FRAME_PREFIX, HttpTokens.SPACE, Tnaf.POW_2_WIDTH, -52, 60, 84, 74, 82, -108, 14, -64, 40, -10, 86, 96, -94, -29, 15, -20, -99, 36, -125, 126, -43, 124, -21, 24, -41, -51, -35, 120, -1, -37, -95, 9, -48, 118, -124, 117, -69, 29, 26, 47, -80, -2, -42, TarConstants.LF_BLK, 99, TarConstants.LF_DIR, -46, 42, 89, 109, 77, 119, -25, -114, 97, -49, -97, -50, 39, -11, ByteCompanionObject.MIN_VALUE, -122, -57, -90, -5, -8, -121, -85, 98, Utf8.REPLACEMENT_BYTE, -33, 72, 0, 20, -102, -67, 91, 4, -110, 2, 37, 101, TarConstants.LF_GNUTYPE_LONGNAME, TarConstants.LF_GNUTYPE_SPARSE, 12, -14, 41, -81, 23, 108, 65, TarConstants.LF_NORMAL, -23, -109, 85, -9, -84, 104, 38, -60, 125, -54, 122, 62, -96, TarConstants.LF_CONTIG, 3, -63, TarConstants.LF_FIFO, 105, 102, 8, 22, -89, PSSSigner.TRAILER_IMPLICIT, -59, -45, 34, -73, 19, 70, 50, -24, 87, -120, 43, -127, -78, 78, 100, 28, -86, -111, TarConstants.LF_PAX_EXTENDED_HEADER_UC, 46, -101, 92, 27, 81, 115, 66, 35, 1, 110, -13, HttpTokens.CARRIAGE_RETURN, -66, 61, 10, Framer.STDIN_FRAME_PREFIX, 31, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, TarConstants.LF_CHR, 25, 123, 94, -22, -34, -117, -53, -87, -116, -115, -83, 73, -126, -28, -70, -61, 21, -47, -32, -119, -4, -79, -71, -75, 7, 121, -72, -31};
    private static final byte[] T3 = {-78, -74, 35, 17, -89, -120, -59, -90, 57, -113, -60, -24, 115, 34, 67, -61, -126, 39, -51, 24, 81, 98, Framer.STDIN_FRAME_PREFIX, -9, 92, 14, HttpTokens.SEMI_COLON, -3, -54, -101, HttpTokens.CARRIAGE_RETURN, 15, 121, -116, Tnaf.POW_2_WIDTH, TarConstants.LF_GNUTYPE_LONGNAME, 116, 28, 10, -114, 124, -108, 7, -57, 94, 20, -95, Framer.ENTER_FRAME_PREFIX, 87, 80, 78, -87, ByteCompanionObject.MIN_VALUE, -39, -17, 100, 65, -49, 60, -18, 46, 19, 41, -70, TarConstants.LF_BLK, 90, -82, -118, 97, TarConstants.LF_CHR, 18, -71, 85, -88, 21, 5, -10, 3, 6, 73, -75, 37, 9, 22, 12, 42, 56, -4, HttpTokens.SPACE, -12, -27, ByteCompanionObject.MAX_VALUE, -41, 49, 43, 102, 111, -1, 114, -122, -16, -93, 47, 120, 0, PSSSigner.TRAILER_IMPLICIT, -52, -30, -80, -15, 66, -76, TarConstants.LF_NORMAL, Framer.STDIN_REQUEST_FRAME_PREFIX, 96, 4, -20, -91, -29, -117, -25, 29, -65, -124, 123, -26, -127, -8, -34, -40, -46, 23, -50, TarConstants.LF_GNUTYPE_LONGLINK, 71, -42, 105, 108, 25, -103, -102, 1, -77, -123, -79, -7, 89, -62, TarConstants.LF_CONTIG, -23, -56, -96, -19, 79, -119, 104, 109, -43, 38, -111, -121, TarConstants.LF_PAX_EXTENDED_HEADER_UC, -67, -55, -104, -36, 117, -64, 118, -11, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, 107, 126, -21, 82, -53, -47, 91, -97, 11, -37, 64, -110, 26, -6, -84, -28, -31, 113, 31, 101, -115, -105, -98, -107, -112, 93, -73, -63, -81, 84, -5, 2, -32, TarConstants.LF_DIR, -69, HttpTokens.COLON, 77, -83, 44, 61, 86, 8, 27, 74, -109, 106, -85, -72, 122, -14, 125, -38, Utf8.REPLACEMENT_BYTE, -2, 62, -66, -22, -86, 68, -58, -48, TarConstants.LF_FIFO, 72, 112, -106, 119, 36, TarConstants.LF_GNUTYPE_SPARSE, -33, -13, -125, 40, 50, 69, 30, -92, -45, -94, 70, 110, -100, -35, 99, -44, -99};
    private boolean forEncryption;
    private long[] internalState;
    private long[][] roundKeys;
    private int roundsAmount;
    private int wordsInBlock;
    private int wordsInKey;
    private long[] workingKey;

    public DSTU7624Engine(int i) throws IllegalArgumentException {
        if (i == 128 || i == 256 || i == 512) {
            this.wordsInBlock = i >>> 6;
            this.internalState = new long[this.wordsInBlock];
            return;
        }
        throw new IllegalArgumentException("unsupported block length: only 128/256/512 are allowed");
    }

    private void addRoundKey(int i) {
        long[] jArr = this.roundKeys[i];
        for (int i2 = 0; i2 < this.wordsInBlock; i2++) {
            long[] jArr2 = this.internalState;
            jArr2[i2] = jArr2[i2] + jArr[i2];
        }
    }

    private void decryptBlock_128(byte[] bArr, int i, byte[] bArr2, int i2) {
        long littleEndianToLong = Pack.littleEndianToLong(bArr, i);
        long littleEndianToLong2 = Pack.littleEndianToLong(bArr, i + 8);
        long[][] jArr = this.roundKeys;
        int i3 = this.roundsAmount;
        long[] jArr2 = jArr[i3];
        long j = littleEndianToLong - jArr2[0];
        long j2 = littleEndianToLong2 - jArr2[1];
        while (true) {
            long mixColumnInv = mixColumnInv(j);
            long mixColumnInv2 = mixColumnInv(j2);
            int i4 = (int) mixColumnInv;
            int i5 = (int) (mixColumnInv >>> 32);
            int i6 = (int) mixColumnInv2;
            int i7 = (int) (mixColumnInv2 >>> 32);
            byte[] bArr3 = T0;
            byte b = bArr3[i4 & 255];
            byte[] bArr4 = T1;
            byte b2 = bArr4[(i4 >>> 8) & 255];
            byte[] bArr5 = T2;
            byte b3 = bArr5[(i4 >>> 16) & 255];
            byte[] bArr6 = T3;
            int i8 = (bArr6[i4 >>> 24] << 24) | ((b3 & UByte.MAX_VALUE) << 16) | (b & UByte.MAX_VALUE) | ((b2 & UByte.MAX_VALUE) << 8);
            byte b4 = bArr3[i7 & 255];
            byte b5 = bArr4[(i7 >>> 8) & 255];
            byte b6 = bArr5[(i7 >>> 16) & 255];
            long j3 = (((bArr6[i7 >>> 24] << 24) | (((b4 & UByte.MAX_VALUE) | ((b5 & UByte.MAX_VALUE) << 8)) | ((b6 & UByte.MAX_VALUE) << 16))) << 32) | (i8 & BodyPartID.bodyIdMax);
            int i9 = (bArr6[i6 >>> 24] << 24) | (bArr3[i6 & 255] & UByte.MAX_VALUE) | ((bArr4[(i6 >>> 8) & 255] & UByte.MAX_VALUE) << 8) | ((bArr5[(i6 >>> 16) & 255] & UByte.MAX_VALUE) << 16);
            byte b7 = bArr3[i5 & 255];
            byte b8 = bArr4[(i5 >>> 8) & 255];
            byte b9 = bArr5[(i5 >>> 16) & 255];
            long j4 = (((bArr6[i5 >>> 24] << 24) | (((b7 & UByte.MAX_VALUE) | ((b8 & UByte.MAX_VALUE) << 8)) | ((b9 & UByte.MAX_VALUE) << 16))) << 32) | (i9 & BodyPartID.bodyIdMax);
            i3--;
            if (i3 == 0) {
                long[] jArr3 = this.roundKeys[0];
                Pack.longToLittleEndian(j3 - jArr3[0], bArr2, i2);
                Pack.longToLittleEndian(j4 - jArr3[1], bArr2, i2 + 8);
                return;
            }
            long[] jArr4 = this.roundKeys[i3];
            j = j3 ^ jArr4[0];
            j2 = j4 ^ jArr4[1];
        }
    }

    private void encryptBlock_128(byte[] bArr, int i, byte[] bArr2, int i2) {
        long littleEndianToLong = Pack.littleEndianToLong(bArr, i);
        long littleEndianToLong2 = Pack.littleEndianToLong(bArr, i + 8);
        long[] jArr = this.roundKeys[0];
        long j = littleEndianToLong + jArr[0];
        long j2 = littleEndianToLong2 + jArr[1];
        int i3 = 0;
        while (true) {
            int i4 = (int) j;
            int i5 = (int) (j >>> 32);
            int i6 = (int) j2;
            int i7 = (int) (j2 >>> 32);
            byte[] bArr3 = S0;
            byte b = bArr3[i4 & 255];
            byte[] bArr4 = S1;
            byte b2 = bArr4[(i4 >>> 8) & 255];
            byte[] bArr5 = S2;
            byte b3 = bArr5[(i4 >>> 16) & 255];
            byte[] bArr6 = S3;
            byte b4 = bArr6[i4 >>> 24];
            int i8 = ((b3 & UByte.MAX_VALUE) << 16) | (b & UByte.MAX_VALUE) | ((b2 & UByte.MAX_VALUE) << 8) | (b4 << 24);
            byte b5 = bArr3[i7 & 255];
            byte b6 = bArr4[(i7 >>> 8) & 255];
            byte b7 = bArr5[(i7 >>> 16) & 255];
            long j3 = (((bArr6[i7 >>> 24] << 24) | (((b5 & UByte.MAX_VALUE) | ((b6 & UByte.MAX_VALUE) << 8)) | ((b7 & UByte.MAX_VALUE) << 16))) << 32) | (i8 & BodyPartID.bodyIdMax);
            byte b8 = bArr3[i6 & 255];
            byte b9 = bArr4[(i6 >>> 8) & 255];
            byte b10 = bArr5[(i6 >>> 16) & 255];
            int i9 = (bArr6[i6 >>> 24] << 24) | (b8 & UByte.MAX_VALUE) | ((b9 & UByte.MAX_VALUE) << 8) | ((b10 & UByte.MAX_VALUE) << 16);
            byte b11 = bArr3[i5 & 255];
            byte b12 = bArr4[(i5 >>> 8) & 255];
            byte b13 = bArr5[(i5 >>> 16) & 255];
            long mixColumn = mixColumn(j3);
            long mixColumn2 = mixColumn((((bArr6[i5 >>> 24] << 24) | (((b11 & UByte.MAX_VALUE) | ((b12 & UByte.MAX_VALUE) << 8)) | ((b13 & UByte.MAX_VALUE) << 16))) << 32) | (i9 & BodyPartID.bodyIdMax));
            i3++;
            int i10 = this.roundsAmount;
            if (i3 == i10) {
                long[] jArr2 = this.roundKeys[i10];
                Pack.longToLittleEndian(mixColumn + jArr2[0], bArr2, i2);
                Pack.longToLittleEndian(mixColumn2 + jArr2[1], bArr2, i2 + 8);
                return;
            }
            long[] jArr3 = this.roundKeys[i3];
            j = mixColumn ^ jArr3[0];
            j2 = mixColumn2 ^ jArr3[1];
        }
    }

    private void invShiftRows() {
        int i = this.wordsInBlock;
        if (i == 2) {
            long[] jArr = this.internalState;
            long j = jArr[0];
            long j2 = jArr[1];
            long j3 = (-4294967296L) & (j ^ j2);
            jArr[0] = j ^ j3;
            jArr[1] = j3 ^ j2;
        } else if (i == 4) {
            long[] jArr2 = this.internalState;
            long j4 = jArr2[0];
            long j5 = jArr2[1];
            long j6 = jArr2[2];
            long j7 = jArr2[3];
            long j8 = (j4 ^ j5) & (-281470681808896L);
            long j9 = j4 ^ j8;
            long j10 = j5 ^ j8;
            long j11 = (j6 ^ j7) & (-281470681808896L);
            long j12 = j6 ^ j11;
            long j13 = j7 ^ j11;
            long j14 = (j9 ^ j12) & (-4294967296L);
            long j15 = j9 ^ j14;
            long j16 = (j10 ^ j13) & 281474976645120L;
            jArr2[0] = j15;
            jArr2[1] = j10 ^ j16;
            jArr2[2] = j12 ^ j14;
            jArr2[3] = j16 ^ j13;
        } else if (i == 8) {
            long[] jArr3 = this.internalState;
            long j17 = jArr3[0];
            long j18 = jArr3[1];
            long j19 = jArr3[2];
            long j20 = jArr3[3];
            long j21 = jArr3[4];
            long j22 = jArr3[5];
            long j23 = jArr3[6];
            long j24 = jArr3[7];
            long j25 = (j17 ^ j18) & (-71777214294589696L);
            long j26 = j17 ^ j25;
            long j27 = j18 ^ j25;
            long j28 = (j19 ^ j20) & (-71777214294589696L);
            long j29 = j19 ^ j28;
            long j30 = j20 ^ j28;
            long j31 = (j21 ^ j22) & (-71777214294589696L);
            long j32 = j21 ^ j31;
            long j33 = j22 ^ j31;
            long j34 = (j23 ^ j24) & (-71777214294589696L);
            long j35 = j23 ^ j34;
            long j36 = j24 ^ j34;
            long j37 = (j26 ^ j29) & (-281470681808896L);
            long j38 = j26 ^ j37;
            long j39 = j29 ^ j37;
            long j40 = (j27 ^ j30) & 72056494543077120L;
            long j41 = j27 ^ j40;
            long j42 = j30 ^ j40;
            long j43 = (j32 ^ j35) & (-281470681808896L);
            long j44 = j32 ^ j43;
            long j45 = j35 ^ j43;
            long j46 = (j33 ^ j36) & 72056494543077120L;
            long j47 = j33 ^ j46;
            long j48 = j36 ^ j46;
            long j49 = (j38 ^ j44) & (-4294967296L);
            long j50 = j38 ^ j49;
            long j51 = j44 ^ j49;
            long j52 = (j41 ^ j47) & 72057594021150720L;
            long j53 = j41 ^ j52;
            long j54 = (j39 ^ j45) & 281474976645120L;
            long j55 = j39 ^ j54;
            long j56 = j54 ^ j45;
            long j57 = (j42 ^ j48) & 1099511627520L;
            jArr3[0] = j50;
            jArr3[1] = j53;
            jArr3[2] = j55;
            jArr3[3] = j42 ^ j57;
            jArr3[4] = j51;
            jArr3[5] = j47 ^ j52;
            jArr3[6] = j56;
            jArr3[7] = j48 ^ j57;
        } else {
            throw new IllegalStateException("unsupported block length: only 128/256/512 are allowed");
        }
    }

    private void invSubBytes() {
        for (int i = 0; i < this.wordsInBlock; i++) {
            long[] jArr = this.internalState;
            long j = jArr[i];
            int i2 = (int) j;
            int i3 = (int) (j >>> 32);
            byte[] bArr = T0;
            byte b = bArr[i2 & 255];
            byte[] bArr2 = T1;
            byte b2 = bArr2[(i2 >>> 8) & 255];
            byte[] bArr3 = T2;
            byte b3 = bArr3[(i2 >>> 16) & 255];
            byte[] bArr4 = T3;
            jArr[i] = (((bArr4[i2 >>> 24] << 24) | (b & UByte.MAX_VALUE) | ((b2 & UByte.MAX_VALUE) << 8) | ((b3 & UByte.MAX_VALUE) << 16)) & BodyPartID.bodyIdMax) | (((((bArr[i3 & 255] & UByte.MAX_VALUE) | ((bArr2[(i3 >>> 8) & 255] & UByte.MAX_VALUE) << 8)) | ((bArr3[(i3 >>> 16) & 255] & UByte.MAX_VALUE) << 16)) | (bArr4[i3 >>> 24] << 24)) << 32);
        }
    }

    private static long mixColumn(long j) {
        long mulX = mulX(j);
        long rotate = rotate(8, j) ^ j;
        long rotate2 = (rotate ^ rotate(16, rotate)) ^ rotate(48, j);
        return ((rotate(32, mulX2((j ^ rotate2) ^ mulX)) ^ rotate2) ^ rotate(40, mulX)) ^ rotate(48, mulX);
    }

    private static long mixColumnInv(long j) {
        long rotate = rotate(8, j) ^ j;
        long rotate2 = (rotate ^ rotate(32, rotate)) ^ rotate(48, j);
        long j2 = rotate2 ^ j;
        long rotate3 = rotate(48, j);
        long rotate4 = rotate(56, j);
        long rotate5 = rotate(16, rotate2);
        return mulX(rotate(40, ((j ^ rotate(32, j2)) ^ rotate4) ^ mulX(((rotate3 ^ (rotate(24, j) ^ j2)) ^ rotate4) ^ mulX(mulX(mulX(rotate(40, mulX(mulX(j2 ^ rotate4) ^ rotate(56, j2)) ^ j) ^ (rotate(16, j2) ^ j)) ^ (j2 ^ rotate3)) ^ rotate5)))) ^ rotate2;
    }

    private void mixColumns() {
        for (int i = 0; i < this.wordsInBlock; i++) {
            long[] jArr = this.internalState;
            jArr[i] = mixColumn(jArr[i]);
        }
    }

    private void mixColumnsInv() {
        for (int i = 0; i < this.wordsInBlock; i++) {
            long[] jArr = this.internalState;
            jArr[i] = mixColumnInv(jArr[i]);
        }
    }

    private static long mulX(long j) {
        return (((j & (-9187201950435737472L)) >>> 7) * 29) ^ ((9187201950435737471L & j) << 1);
    }

    private static long mulX2(long j) {
        return (((j & 4629771061636907072L) >>> 6) * 29) ^ (((4557430888798830399L & j) << 2) ^ ((((-9187201950435737472L) & j) >>> 6) * 29));
    }

    private static long rotate(int i, long j) {
        return (j << (-i)) | (j >>> i);
    }

    private void rotateLeft(long[] jArr, long[] jArr2) {
        int i = this.wordsInBlock;
        if (i == 2) {
            long j = jArr[0];
            long j2 = jArr[1];
            jArr2[0] = (j >>> 56) | (j2 << 8);
            jArr2[1] = (j << 8) | (j2 >>> 56);
        } else if (i == 4) {
            long j3 = jArr[0];
            long j4 = jArr[1];
            long j5 = jArr[2];
            long j6 = jArr[3];
            jArr2[0] = (j4 >>> 24) | (j5 << 40);
            jArr2[1] = (j5 >>> 24) | (j6 << 40);
            jArr2[2] = (j6 >>> 24) | (j3 << 40);
            jArr2[3] = (j3 >>> 24) | (j4 << 40);
        } else if (i == 8) {
            long j7 = jArr[0];
            long j8 = jArr[1];
            long j9 = jArr[2];
            long j10 = jArr[3];
            long j11 = jArr[4];
            long j12 = jArr[5];
            long j13 = jArr[6];
            long j14 = jArr[7];
            jArr2[0] = (j9 >>> 24) | (j10 << 40);
            jArr2[1] = (j10 >>> 24) | (j11 << 40);
            jArr2[2] = (j11 >>> 24) | (j12 << 40);
            jArr2[3] = (j12 >>> 24) | (j13 << 40);
            jArr2[4] = (j13 >>> 24) | (j14 << 40);
            jArr2[5] = (j14 >>> 24) | (j7 << 40);
            jArr2[6] = (j7 >>> 24) | (j8 << 40);
            jArr2[7] = (j8 >>> 24) | (j9 << 40);
        } else {
            throw new IllegalStateException("unsupported block length: only 128/256/512 are allowed");
        }
    }

    private void shiftRows() {
        int i = this.wordsInBlock;
        if (i == 2) {
            long[] jArr = this.internalState;
            long j = jArr[0];
            long j2 = jArr[1];
            long j3 = (-4294967296L) & (j ^ j2);
            jArr[0] = j ^ j3;
            jArr[1] = j3 ^ j2;
        } else if (i == 4) {
            long[] jArr2 = this.internalState;
            long j4 = jArr2[0];
            long j5 = jArr2[1];
            long j6 = jArr2[2];
            long j7 = jArr2[3];
            long j8 = (j4 ^ j6) & (-4294967296L);
            long j9 = j4 ^ j8;
            long j10 = j6 ^ j8;
            long j11 = (j5 ^ j7) & 281474976645120L;
            long j12 = j5 ^ j11;
            long j13 = j7 ^ j11;
            long j14 = (j9 ^ j12) & (-281470681808896L);
            long j15 = (j10 ^ j13) & (-281470681808896L);
            jArr2[0] = j9 ^ j14;
            jArr2[1] = j12 ^ j14;
            jArr2[2] = j10 ^ j15;
            jArr2[3] = j13 ^ j15;
        } else if (i == 8) {
            long[] jArr3 = this.internalState;
            long j16 = jArr3[0];
            long j17 = jArr3[1];
            long j18 = jArr3[2];
            long j19 = jArr3[3];
            long j20 = jArr3[4];
            long j21 = jArr3[5];
            long j22 = jArr3[6];
            long j23 = jArr3[7];
            long j24 = (j16 ^ j20) & (-4294967296L);
            long j25 = j16 ^ j24;
            long j26 = j20 ^ j24;
            long j27 = (j17 ^ j21) & 72057594021150720L;
            long j28 = j17 ^ j27;
            long j29 = j21 ^ j27;
            long j30 = (j18 ^ j22) & 281474976645120L;
            long j31 = j18 ^ j30;
            long j32 = j22 ^ j30;
            long j33 = (j19 ^ j23) & 1099511627520L;
            long j34 = j19 ^ j33;
            long j35 = j23 ^ j33;
            long j36 = (j25 ^ j31) & (-281470681808896L);
            long j37 = j25 ^ j36;
            long j38 = j31 ^ j36;
            long j39 = (j28 ^ j34) & 72056494543077120L;
            long j40 = j28 ^ j39;
            long j41 = j34 ^ j39;
            long j42 = (j26 ^ j32) & (-281470681808896L);
            long j43 = j26 ^ j42;
            long j44 = j32 ^ j42;
            long j45 = (j29 ^ j35) & 72056494543077120L;
            long j46 = j29 ^ j45;
            long j47 = j35 ^ j45;
            long j48 = (j37 ^ j40) & (-71777214294589696L);
            long j49 = j37 ^ j48;
            long j50 = j40 ^ j48;
            long j51 = (j38 ^ j41) & (-71777214294589696L);
            long j52 = j38 ^ j51;
            long j53 = j41 ^ j51;
            long j54 = (j43 ^ j46) & (-71777214294589696L);
            long j55 = j43 ^ j54;
            long j56 = j46 ^ j54;
            long j57 = (j44 ^ j47) & (-71777214294589696L);
            jArr3[0] = j49;
            jArr3[1] = j50;
            jArr3[2] = j52;
            jArr3[3] = j53;
            jArr3[4] = j55;
            jArr3[5] = j56;
            jArr3[6] = j44 ^ j57;
            jArr3[7] = j47 ^ j57;
        } else {
            throw new IllegalStateException("unsupported block length: only 128/256/512 are allowed");
        }
    }

    private void subBytes() {
        for (int i = 0; i < this.wordsInBlock; i++) {
            long[] jArr = this.internalState;
            long j = jArr[i];
            int i2 = (int) j;
            int i3 = (int) (j >>> 32);
            byte[] bArr = S0;
            byte b = bArr[i2 & 255];
            byte[] bArr2 = S1;
            byte b2 = bArr2[(i2 >>> 8) & 255];
            byte[] bArr3 = S2;
            byte b3 = bArr3[(i2 >>> 16) & 255];
            byte[] bArr4 = S3;
            jArr[i] = (((bArr4[i2 >>> 24] << 24) | (b & UByte.MAX_VALUE) | ((b2 & UByte.MAX_VALUE) << 8) | ((b3 & UByte.MAX_VALUE) << 16)) & BodyPartID.bodyIdMax) | (((((bArr[i3 & 255] & UByte.MAX_VALUE) | ((bArr2[(i3 >>> 8) & 255] & UByte.MAX_VALUE) << 8)) | ((bArr3[(i3 >>> 16) & 255] & UByte.MAX_VALUE) << 16)) | (bArr4[i3 >>> 24] << 24)) << 32);
        }
    }

    private void subRoundKey(int i) {
        long[] jArr = this.roundKeys[i];
        for (int i2 = 0; i2 < this.wordsInBlock; i2++) {
            long[] jArr2 = this.internalState;
            jArr2[i2] = jArr2[i2] - jArr[i2];
        }
    }

    private void workingKeyExpandEven(long[] jArr, long[] jArr2) {
        int i;
        int i2;
        int i3 = this.wordsInKey;
        long[] jArr3 = new long[i3];
        long[] jArr4 = new long[this.wordsInBlock];
        System.arraycopy(jArr, 0, jArr3, 0, i3);
        long j = 281479271743489L;
        int i4 = 0;
        while (true) {
            for (int i5 = 0; i5 < this.wordsInBlock; i5++) {
                jArr4[i5] = jArr2[i5] + j;
            }
            for (int i6 = 0; i6 < this.wordsInBlock; i6++) {
                this.internalState[i6] = jArr3[i6] + jArr4[i6];
            }
            subBytes();
            shiftRows();
            mixColumns();
            for (int i7 = 0; i7 < this.wordsInBlock; i7++) {
                long[] jArr5 = this.internalState;
                jArr5[i7] = jArr5[i7] ^ jArr4[i7];
            }
            subBytes();
            shiftRows();
            mixColumns();
            int i8 = 0;
            while (true) {
                i = this.wordsInBlock;
                if (i8 >= i) {
                    break;
                }
                long[] jArr6 = this.internalState;
                jArr6[i8] = jArr6[i8] + jArr4[i8];
                i8++;
            }
            System.arraycopy(this.internalState, 0, this.roundKeys[i4], 0, i);
            if (this.roundsAmount != i4) {
                if (this.wordsInBlock != this.wordsInKey) {
                    i4 += 2;
                    j <<= 1;
                    for (int i9 = 0; i9 < this.wordsInBlock; i9++) {
                        jArr4[i9] = jArr2[i9] + j;
                    }
                    int i10 = 0;
                    while (true) {
                        int i11 = this.wordsInBlock;
                        if (i10 >= i11) {
                            break;
                        }
                        this.internalState[i10] = jArr3[i11 + i10] + jArr4[i10];
                        i10++;
                    }
                    subBytes();
                    shiftRows();
                    mixColumns();
                    for (int i12 = 0; i12 < this.wordsInBlock; i12++) {
                        long[] jArr7 = this.internalState;
                        jArr7[i12] = jArr7[i12] ^ jArr4[i12];
                    }
                    subBytes();
                    shiftRows();
                    mixColumns();
                    int i13 = 0;
                    while (true) {
                        i2 = this.wordsInBlock;
                        if (i13 >= i2) {
                            break;
                        }
                        long[] jArr8 = this.internalState;
                        jArr8[i13] = jArr8[i13] + jArr4[i13];
                        i13++;
                    }
                    System.arraycopy(this.internalState, 0, this.roundKeys[i4], 0, i2);
                    if (this.roundsAmount == i4) {
                        return;
                    }
                }
                i4 += 2;
                j <<= 1;
                long j2 = jArr3[0];
                for (int i14 = 1; i14 < jArr3.length; i14++) {
                    jArr3[i14 - 1] = jArr3[i14];
                }
                jArr3[jArr3.length - 1] = j2;
            } else {
                return;
            }
        }
    }

    private void workingKeyExpandKT(long[] jArr, long[] jArr2) {
        int i = this.wordsInBlock;
        long[] jArr3 = new long[i];
        long[] jArr4 = new long[i];
        this.internalState = new long[i];
        long[] jArr5 = this.internalState;
        long j = jArr5[0];
        int i2 = this.wordsInKey;
        jArr5[0] = j + i + i2 + 1;
        if (i == i2) {
            System.arraycopy(jArr, 0, jArr3, 0, jArr3.length);
            System.arraycopy(jArr, 0, jArr4, 0, jArr4.length);
        } else {
            System.arraycopy(jArr, 0, jArr3, 0, i);
            int i3 = this.wordsInBlock;
            System.arraycopy(jArr, i3, jArr4, 0, i3);
        }
        int i4 = 0;
        while (true) {
            long[] jArr6 = this.internalState;
            if (i4 >= jArr6.length) {
                break;
            }
            jArr6[i4] = jArr6[i4] + jArr3[i4];
            i4++;
        }
        subBytes();
        shiftRows();
        mixColumns();
        int i5 = 0;
        while (true) {
            long[] jArr7 = this.internalState;
            if (i5 >= jArr7.length) {
                break;
            }
            jArr7[i5] = jArr7[i5] ^ jArr4[i5];
            i5++;
        }
        subBytes();
        shiftRows();
        mixColumns();
        int i6 = 0;
        while (true) {
            long[] jArr8 = this.internalState;
            if (i6 < jArr8.length) {
                jArr8[i6] = jArr8[i6] + jArr3[i6];
                i6++;
            } else {
                subBytes();
                shiftRows();
                mixColumns();
                System.arraycopy(this.internalState, 0, jArr2, 0, this.wordsInBlock);
                return;
            }
        }
    }

    private void workingKeyExpandOdd() {
        for (int i = 1; i < this.roundsAmount; i += 2) {
            long[][] jArr = this.roundKeys;
            rotateLeft(jArr[i - 1], jArr[i]);
        }
    }

    private void xorRoundKey(int i) {
        long[] jArr = this.roundKeys[i];
        for (int i2 = 0; i2 < this.wordsInBlock; i2++) {
            long[] jArr2 = this.internalState;
            jArr2[i2] = jArr2[i2] ^ jArr[i2];
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "DSTU7624";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return this.wordsInBlock << 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005b A[LOOP:0: B:23:0x0056->B:25:0x005b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064 A[EDGE_INSN: B:34:0x0064->B:26:0x0064 ?: BREAK  , SYNTHETIC] */
    @Override // org.bouncycastle.crypto.BlockCipher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void init(boolean r5, org.bouncycastle.crypto.CipherParameters r6) throws java.lang.IllegalArgumentException {
        /*
            r4 = this;
            boolean r0 = r6 instanceof org.bouncycastle.crypto.params.KeyParameter
            if (r0 == 0) goto L_0x008e
            r4.forEncryption = r5
            org.bouncycastle.crypto.params.KeyParameter r6 = (org.bouncycastle.crypto.params.KeyParameter) r6
            byte[] r5 = r6.getKey()
            int r6 = r5.length
            int r6 = r6 << 3
            int r0 = r4.wordsInBlock
            int r0 = r0 << 6
            r1 = 512(0x200, float:7.175E-43)
            r2 = 256(0x100, float:3.59E-43)
            r3 = 128(0x80, float:1.794E-43)
            if (r6 == r3) goto L_0x0028
            if (r6 == r2) goto L_0x0028
            if (r6 != r1) goto L_0x0020
            goto L_0x0028
        L_0x0020:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "unsupported key length: only 128/256/512 are allowed"
            r5.<init>(r6)
            throw r5
        L_0x0028:
            if (r6 == r0) goto L_0x0037
            int r0 = r0 * 2
            if (r6 != r0) goto L_0x002f
            goto L_0x0037
        L_0x002f:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Unsupported key length"
            r5.<init>(r6)
            throw r5
        L_0x0037:
            if (r6 == r3) goto L_0x0044
            if (r6 == r2) goto L_0x0041
            if (r6 == r1) goto L_0x003e
            goto L_0x0048
        L_0x003e:
            r0 = 18
            goto L_0x0046
        L_0x0041:
            r0 = 14
            goto L_0x0046
        L_0x0044:
            r0 = 10
        L_0x0046:
            r4.roundsAmount = r0
        L_0x0048:
            int r0 = r6 >>> 6
            r4.wordsInKey = r0
            int r0 = r4.roundsAmount
            int r0 = r0 + 1
            long[][] r0 = new long[r0]
            r4.roundKeys = r0
            r0 = 0
            r1 = 0
        L_0x0056:
            long[][] r2 = r4.roundKeys
            int r3 = r2.length
            if (r1 >= r3) goto L_0x0064
            int r3 = r4.wordsInBlock
            long[] r3 = new long[r3]
            r2[r1] = r3
            int r1 = r1 + 1
            goto L_0x0056
        L_0x0064:
            int r1 = r4.wordsInKey
            long[] r1 = new long[r1]
            r4.workingKey = r1
            int r1 = r5.length
            int r6 = r6 >>> 3
            if (r1 != r6) goto L_0x0086
            long[] r6 = r4.workingKey
            org.bouncycastle.util.Pack.littleEndianToLong(r5, r0, r6)
            int r5 = r4.wordsInBlock
            long[] r5 = new long[r5]
            long[] r6 = r4.workingKey
            r4.workingKeyExpandKT(r6, r5)
            long[] r6 = r4.workingKey
            r4.workingKeyExpandEven(r6, r5)
            r4.workingKeyExpandOdd()
            return
        L_0x0086:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Invalid key parameter passed to DSTU7624Engine init"
            r5.<init>(r6)
            throw r5
        L_0x008e:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Invalid parameter passed to DSTU7624Engine init"
            r5.<init>(r6)
            goto L_0x0097
        L_0x0096:
            throw r5
        L_0x0097:
            goto L_0x0096
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.engines.DSTU7624Engine.init(boolean, org.bouncycastle.crypto.CipherParameters):void");
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) throws DataLengthException, IllegalStateException {
        int i3;
        if (this.workingKey == null) {
            throw new IllegalStateException("DSTU7624Engine not initialised");
        } else if (getBlockSize() + i > bArr.length) {
            throw new DataLengthException("Input buffer too short");
        } else if (getBlockSize() + i2 <= bArr2.length) {
            int i4 = 0;
            if (this.forEncryption) {
                if (this.wordsInBlock != 2) {
                    Pack.littleEndianToLong(bArr, i, this.internalState);
                    addRoundKey(0);
                    while (true) {
                        subBytes();
                        shiftRows();
                        mixColumns();
                        i4++;
                        i3 = this.roundsAmount;
                        if (i4 == i3) {
                            break;
                        }
                        xorRoundKey(i4);
                    }
                    addRoundKey(i3);
                    Pack.longToLittleEndian(this.internalState, bArr2, i2);
                } else {
                    encryptBlock_128(bArr, i, bArr2, i2);
                }
            } else if (this.wordsInBlock != 2) {
                Pack.littleEndianToLong(bArr, i, this.internalState);
                subRoundKey(this.roundsAmount);
                int i5 = this.roundsAmount;
                while (true) {
                    mixColumnsInv();
                    invShiftRows();
                    invSubBytes();
                    i5--;
                    if (i5 == 0) {
                        break;
                    }
                    xorRoundKey(i5);
                }
                subRoundKey(0);
                Pack.longToLittleEndian(this.internalState, bArr2, i2);
            } else {
                decryptBlock_128(bArr, i, bArr2, i2);
            }
            return getBlockSize();
        } else {
            throw new OutputLengthException("Output buffer too short");
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
        Arrays.fill(this.internalState, 0L);
    }
}
