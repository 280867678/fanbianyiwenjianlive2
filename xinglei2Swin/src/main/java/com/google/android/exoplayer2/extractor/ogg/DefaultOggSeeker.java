package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekMap.SeekPoints;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Assertions;
import java.io.EOFException;
import java.io.IOException;
import org.apache.commons.compress.archivers.tar.TarConstants;

final class DefaultOggSeeker implements OggSeeker {
    private static final int DEFAULT_OFFSET = 30000;
    public static final int MATCH_BYTE_RANGE = 100000;
    public static final int MATCH_RANGE = 72000;
    private static final int STATE_IDLE = 3;
    private static final int STATE_READ_LAST_PAGE = 1;
    private static final int STATE_SEEK = 2;
    private static final int STATE_SEEK_TO_END = 0;
    private long end;
    private long endGranule;
    private final long endPosition;
    private final OggPageHeader pageHeader = new OggPageHeader();
    private long positionBeforeSeekToEnd;
    private long start;
    private long startGranule;
    private final long startPosition;
    private int state;
    private final StreamReader streamReader;
    private long targetGranule;
    private long totalGranules;

    private class OggSeekMap implements SeekMap {
        public boolean isSeekable() {
            return true;
        }

        private OggSeekMap() {
        }

        public SeekPoints getSeekPoints(long j) {
            if (j == 0) {
                return new SeekPoints(new SeekPoint(0, DefaultOggSeeker.this.startPosition));
            }
            long convertTimeToGranule = DefaultOggSeeker.this.streamReader.convertTimeToGranule(j);
            DefaultOggSeeker defaultOggSeeker = DefaultOggSeeker.this;
            return new SeekPoints(new SeekPoint(j, defaultOggSeeker.getEstimatedPosition(defaultOggSeeker.startPosition, convertTimeToGranule, 30000)));
        }

        public long getDurationUs() {
            return DefaultOggSeeker.this.streamReader.convertGranuleToTime(DefaultOggSeeker.this.totalGranules);
        }
    }

    public DefaultOggSeeker(long j, long j2, StreamReader streamReader, int i, long j3) {
        boolean z = j >= 0 && j2 > j;
        Assertions.checkArgument(z);
        this.streamReader = streamReader;
        this.startPosition = j;
        this.endPosition = j2;
        if (((long) i) == j2 - j) {
            this.totalGranules = j3;
            this.state = 3;
            return;
        }
        this.state = 0;
    }

    public long read(ExtractorInput extractorInput) throws IOException, InterruptedException {
        int i = this.state;
        long j;
        if (i == 0) {
            this.positionBeforeSeekToEnd = extractorInput.getPosition();
            this.state = 1;
            j = this.endPosition - 65307;
            if (j > this.positionBeforeSeekToEnd) {
                return j;
            }
        } else if (i != 1) {
            if (i == 2) {
                j = this.targetGranule;
                long j2 = 0;
                if (j != 0) {
                    j = getNextSeekPosition(j, extractorInput);
                    if (j >= 0) {
                        return j;
                    }
                    j2 = skipToPageOfGranule(extractorInput, this.targetGranule, -(j + 2));
                }
                this.state = 3;
                return -(j2 + 2);
            } else if (i == 3) {
                return -1;
            } else {
                throw new IllegalStateException();
            }
        }
        this.totalGranules = readGranuleOfLastPage(extractorInput);
        this.state = 3;
        return this.positionBeforeSeekToEnd;
    }

    public long startSeek(long j) {
        boolean z;
        long j2;
        int i = this.state;
        if (i != 3) {
            if (i != 2) {
                z = false;
                Assertions.checkArgument(z);
                j2 = 0;
                if (j == 0) {
                    j2 = this.streamReader.convertTimeToGranule(j);
                }
                this.targetGranule = j2;
                this.state = 2;
                resetSeeking();
                return this.targetGranule;
            }
        }
        z = true;
        Assertions.checkArgument(z);
        j2 = 0;
        if (j == 0) {
            j2 = this.streamReader.convertTimeToGranule(j);
        }
        this.targetGranule = j2;
        this.state = 2;
        resetSeeking();
        return this.targetGranule;
    }

    public OggSeekMap createSeekMap() {
        return this.totalGranules != 0 ? new OggSeekMap() : null;
    }

    public void resetSeeking() {
        this.start = this.startPosition;
        this.end = this.endPosition;
        this.startGranule = 0;
        this.endGranule = this.totalGranules;
    }

    public long getNextSeekPosition(long j, ExtractorInput extractorInput) throws IOException, InterruptedException {
        ExtractorInput extractorInput2 = extractorInput;
        long j2 = 2;
        if (this.start == this.end) {
            return -(r0.startGranule + 2);
        }
        long position = extractorInput.getPosition();
        if (skipToNextPage(extractorInput2, r0.end)) {
            r0.pageHeader.populate(extractorInput2, false);
            extractorInput.resetPeekPosition();
            OggPageHeader oggPageHeader = r0.pageHeader;
            long j3 = j - oggPageHeader.granulePosition;
            int i = oggPageHeader.headerSize + oggPageHeader.bodySize;
            if (j3 >= 0) {
                if (j3 <= 72000) {
                    extractorInput2.skipFully(i);
                    return -(r0.pageHeader.granulePosition + 2);
                }
            }
            if (j3 < 0) {
                r0.end = position;
                r0.endGranule = r0.pageHeader.granulePosition;
            } else {
                long j4 = (long) i;
                r0.start = extractorInput.getPosition() + j4;
                r0.startGranule = r0.pageHeader.granulePosition;
                if ((r0.end - r0.start) + j4 < 100000) {
                    extractorInput2.skipFully(i);
                    return -(r0.startGranule + 2);
                }
            }
            position = r0.end;
            long j5 = r0.start;
            if (position - j5 < 100000) {
                r0.end = j5;
                return j5;
            }
            position = (long) i;
            if (j3 > 0) {
                j2 = 1;
            }
            j2 = extractorInput.getPosition() - (position * j2);
            long j6 = r0.end;
            j5 = r0.start;
            return Math.min(Math.max(j2 + ((j3 * (j6 - j5)) / (r0.endGranule - r0.startGranule)), j5), r0.end - 1);
        }
        long j7 = r0.start;
        if (j7 != position) {
            return j7;
        }
        throw new IOException("No ogg page can be found.");
    }

    private long getEstimatedPosition(long j, long j2, long j3) {
        long j4 = this.endPosition;
        long j5 = this.startPosition;
        j += ((j2 * (j4 - j5)) / this.totalGranules) - j3;
        if (j < j5) {
            j = j5;
        }
        j2 = this.endPosition;
        return j >= j2 ? j2 - 1 : j;
    }

    void skipToNextPage(ExtractorInput extractorInput) throws IOException, InterruptedException {
        if (skipToNextPage(extractorInput, this.endPosition) == null) {
            throw new EOFException();
        }
    }

    boolean skipToNextPage(ExtractorInput extractorInput, long j) throws IOException, InterruptedException {
        j = Math.min(j + 3, this.endPosition);
        byte[] bArr = new byte[2048];
        int length = bArr.length;
        while (true) {
            int position;
            int i = 0;
            if (extractorInput.getPosition() + ((long) length) > j) {
                position = (int) (j - extractorInput.getPosition());
                if (position < 4) {
                    return false;
                }
                length = position;
            }
            extractorInput.peekFully(bArr, 0, length, false);
            while (true) {
                position = length - 3;
                if (i >= position) {
                    break;
                } else if (bArr[i] == (byte) 79 && bArr[i + 1] == TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER && bArr[i + 2] == TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER && bArr[i + 3] == TarConstants.LF_GNUTYPE_SPARSE) {
                    extractorInput.skipFully(i);
                    return true;
                } else {
                    i++;
                }
            }
            extractorInput.skipFully(position);
        }
    }

    long readGranuleOfLastPage(ExtractorInput extractorInput) throws IOException, InterruptedException {
        skipToNextPage(extractorInput);
        this.pageHeader.reset();
        while ((this.pageHeader.type & 4) != 4 && extractorInput.getPosition() < this.endPosition) {
            this.pageHeader.populate(extractorInput, false);
            OggPageHeader oggPageHeader = this.pageHeader;
            extractorInput.skipFully(oggPageHeader.headerSize + oggPageHeader.bodySize);
        }
        return this.pageHeader.granulePosition;
    }

    long skipToPageOfGranule(ExtractorInput extractorInput, long j, long j2) throws IOException, InterruptedException {
        this.pageHeader.populate(extractorInput, false);
        while (true) {
            OggPageHeader oggPageHeader = this.pageHeader;
            if (oggPageHeader.granulePosition < j) {
                extractorInput.skipFully(oggPageHeader.headerSize + oggPageHeader.bodySize);
                j2 = this.pageHeader;
                long j3 = j2.granulePosition;
                j2.populate(extractorInput, false);
                j2 = j3;
            } else {
                extractorInput.resetPeekPosition();
                return j2;
            }
        }
    }
}
