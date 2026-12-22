package io.pkts.packet.gsmtap;

/**
 * GSMTAP V3 Sub Types from the final <a
 * href="https://gitea.osmocom.org/peremen/gsmtapv3/src/branch/master/include/osmocom/core/gsmtapv3.h">GSMTAP
 * V3 header</a>. The draft header defines a subset of these values.
 */
public class GsmTapV3SubType {
    public interface IGsmTapV3SubType {
        static IGsmTapV3SubType valueOf(GsmTapV3Type type, int subType) {
            switch (type) {
                case SIM:
                    return SimSubType.valueOf(subType);
                case BASEBAND_DIAG:
                    return BasebandDiagSubtype.valueOf(subType);
                case TETRA_I1:
                case TETRA_I1_BURST:
                    return TetraSubType.valueOf(subType);
                case GMR1_UM:
                    return Gmr1SubType.valueOf(subType);
                case E1T1:
                    return E1T1SubType.valueOf(subType);
                case WMX_BURST:
                    return WmxBurstSubType.valueOf(subType);
                case UM:
                    return UMSubtype.valueOf(subType);
                case UM_BURST:
                    return UmBurstSubType.valueOf(subType);
                case UMTS_RRC:
                    return UmtsRRCSubType.valueOf(subType);
                case LTE_RRC:
                    return LteRRCSubType.valueOf(subType);
                case NR_RRC:
                    return NrRRCSubType.valueOf(subType);
                case NAS_EPS:
                case NAS_5GS:
                    return NASSubType.valueOf(subType);
                default:
                    return UnknownSubType.UNKNOWN;
            }
        }
    }

    public enum UnknownSubType implements IGsmTapV3SubType {
        UNKNOWN
    }

    public enum SimSubType implements IGsmTapV3SubType {
        UNKNOWN(-1),
        APDU(0x0001), /* APDU data (complete APDU) */
        ATR(0x0002), /* card ATR data */
        PPS_REQ(0x0003), /* PPS request data */
        PPS_RSP(0x0004), /* PPS response data */
        TPDU_HDR(0x0005), /* TPDU command header */
        TPDU_CMD(0x0006), /* TPDU command body */
        TPDU_RSP(0x0007), /* TPDU response body */
        TPDU_SW(0x0008); /* TPDU response trailer */

        private final int index;
        private static final SimSubType[] values = values();

        SimSubType(int index) {
            this.index = index;
        }

        public static SimSubType valueOf(int x) {
            for (SimSubType type : values) {
                if (type.index == x) {
                    return type;
                }
            }
            return UNKNOWN;
        }
    }

    public enum BasebandDiagSubtype implements IGsmTapV3SubType {
        UNKNOWN(-1),
        QUALCOMM(0x0001), /* Qualcomm DIAG */
        SAMSUNG(0x0002), /* Samsung SDM */
        MEDIATEK(0x0003),
        UNISOC(0x0004),
        HISILICON(0x0005),
        INTEL(0x0006);

        private final int index;
        private static final BasebandDiagSubtype[] values = values();

        BasebandDiagSubtype(int index) {
            this.index = index;
        }

        public static BasebandDiagSubtype valueOf(int x) {
            for (BasebandDiagSubtype type : values) {
                if (type.index == x) {
                    return type;
                }
            }
            return UNKNOWN;
        }
    }

    public enum TetraSubType implements IGsmTapV3SubType {
        UNKNOWN(-1),
        BSCH(0x0001),
        AACH(0x0002),
        SCH_HU(0x0003),
        SCH_HD(0x0004),
        SCH_F(0x0005),
        BNCH(0x0006),
        STCH(0x0007),
        TCH_F(0x0008),
        DMO_SCH_S(0x0009),
        DMO_SCH_H(0x000a),
        DMO_SCH_F(0x000b),
        DMO_STCH(0x000c),
        DMO_TCH(0x000d);

        private final int index;
        private static final TetraSubType[] values = values();

        TetraSubType(int index) {
            this.index = index;
        }

        public static TetraSubType valueOf(int x) {
            for (TetraSubType type : values) {
                if (type.index == x) {
                    return type;
                }
            }
            return UNKNOWN;
        }
    }

    /** TCH3, TCH6 and TCH9 are also listed combined with the channels they can carry. */
    public enum Gmr1SubType implements IGsmTapV3SubType {
        UNKNOWN(-1),
        BCCH(0x0001),
        CCCH(0x0002), /* either AGCH or PCH */
        PCH(0x0003),
        AGCH(0x0004),
        BACH(0x0005),
        RACH(0x0006),
        CBCH(0x0007),
        SDCCH(0x0008),
        TACCH(0x0009),
        GBCH(0x000a),
        TCH3(0x0100),
        TCH3_FACCH(0x0102),
        TCH3_DKAB(0x0103),
        TCH6(0x0200),
        TCH6_SACCH(0x0201),
        TCH6_FACCH(0x0202),
        TCH9(0x0300),
        TCH9_SACCH(0x0301),
        TCH9_FACCH(0x0302);

        private final int index;
        private static final Gmr1SubType[] values = values();

        Gmr1SubType(int index) {
            this.index = index;
        }

        public static Gmr1SubType valueOf(int x) {
            for (Gmr1SubType type : values) {
                if (type.index == x) {
                    return type;
                }
            }
            return UNKNOWN;
        }
    }

    public enum E1T1SubType implements IGsmTapV3SubType {
        UNKNOWN(-1),
        LAPD(0x0001), /* Q.921 LAPD */
        FR(0x0002), /* Frame Relay */
        RAW(0x0003), /* raw/transparent B-channel */
        TRAU16(0x0004), /* 16k TRAU frames; sub-slot 0-3 */
        TRAU8(0x0005); /* 8k TRAU frames; sub-slot 0-7 */

        private final int index;
        private static final E1T1SubType[] values = values();

        E1T1SubType(int index) {
            this.index = index;
        }

        public static E1T1SubType valueOf(int x) {
            for (E1T1SubType type : values) {
                if (type.index == x) {
                    return type;
                }
            }
            return UNKNOWN;
        }
    }

    public enum WmxBurstSubType implements IGsmTapV3SubType {
        UNKNOWN(-1),
        CDMA_CODE(0x0001), /* WiMAX CDMA Code Attribute burst */
        FCH(0x0002), /* WiMAX FCH burst */
        FFB(0x0003), /* WiMAX Fast Feedback burst */
        PDU(0x0004), /* WiMAX PDU burst */
        HACK(0x0005), /* WiMAX HARQ ACK burst */
        PHY_ATTRIBUTES(0x0006); /* WiMAX PHY Attributes burst */

        private final int index;
        private static final WmxBurstSubType[] values = values();

        WmxBurstSubType(int index) {
            this.index = index;
        }

        public static WmxBurstSubType valueOf(int x) {
            for (WmxBurstSubType type : values) {
                if (type.index == x) {
                    return type;
                }
            }
            return UNKNOWN;
        }
    }

    public enum UMSubtype implements IGsmTapV3SubType {
        UNKNOWN(0x0000),
        BCCH(0x0001),
        CCCH(0x0002),
        RACH(0x0003),
        AGCH(0x0004),
        PCH(0x0005),
        SDCCH(0x0006),
        SDCCH4(0x0007),
        SDCCH8(0x0008),
        FACCH_F(0x0009),
        FACCH_H(0x000a),
        PACCH(0x000b),
        CBCH52(0x000c),
        PDCH(0x000d),
        PTCCH(0x000e),
        CBCH51(0x000f),
        VOICE_F(0x0010), /* voice codec payload (FR/EFR/AMR) */
        VOICE_H(0x0011), /* voice codec payload (HR/AMR) */
        ACCH(0x0100),
        GPRS_CS1(0x0201),
        GPRS_CS2(0x0202),
        GPRS_CS3(0x0203),
        GPRS_CS4(0x0204),
        GPRS_MCS0(0x0300),
        GPRS_MCS1(0x0301),
        GPRS_MCS2(0x0302),
        GPRS_MCS3(0x0303),
        GPRS_MCS4(0x0304),
        GPRS_MCS5(0x0305),
        GPRS_MCS6(0x0306),
        GPRS_MCS7(0x0307),
        GPRS_MCS8(0x0308),
        GPRS_MCS9(0x0309);

        private final int index;
        private static final UMSubtype[] values = values();

        UMSubtype(int index) {
            this.index = index;
        }

        public static UMSubtype valueOf(int x) {
            for (UMSubtype type : values) {
                if (type.index == x) {
                    return type;
                }
            }
            return UNKNOWN;
        }
    }

    public enum UmBurstSubType implements IGsmTapV3SubType {
        UNKNOWN(-1),
        FCCH(0x0001),
        PARTIAL_SCH(0x0002),
        SCH(0x0003),
        CTS_SCH(0x0004),
        COMPACT_SCH(0x0005),
        NORMAL(0x0006),
        DUMMY(0x0007),
        ACCESS(0x0008),
        NONE(0x0009);

        private final int index;
        private static final UmBurstSubType[] values = values();

        UmBurstSubType(int index) {
            this.index = index;
        }

        public static UmBurstSubType valueOf(int x) {
            for (UmBurstSubType type : values) {
                if (type.index == x) {
                    return type;
                }
            }
            return UNKNOWN;
        }
    }

    public enum UmtsRRCSubType implements IGsmTapV3SubType {
        UNKNOWN(-1),
        DL_DCCH(0x0001),
        UL_DCCH(0x0002),
        DL_CCCH(0x0003),
        UL_CCCH(0x0004),
        PCCH(0x0005),
        DL_SHCCH(0x0006),
        UL_SHCCH(0x0007),
        BCCH_FACH(0x0008),
        BCCH_BCH(0x0009),
        BCCH_BCH2(0x000a),
        MCCH(0x000b),
        MSCH(0x000c),
        HANDOVER_TO_UTRAN_COMMAND(0x0101),
        INTER_RAT_HANDOVER_INFO(0x0102),
        SYSTEM_INFORMATION_BCH(0x0103),
        SYSTEM_INFORMATION_CONTAINER(0x0104),
        UE_RADIO_ACCESS_CAPABILITY_INFO(0x0105),
        MASTER_INFORMATION_BLOCK(0x0106),
        SYS_INFO_TYPE1(0x0107),
        SYS_INFO_TYPE2(0x0108),
        SYS_INFO_TYPE3(0x0109),
        SYS_INFO_TYPE4(0x010a),
        SYS_INFO_TYPE5(0x010b),
        SYS_INFO_TYPE5BIS(0x010c),
        SYS_INFO_TYPE6(0x010d),
        SYS_INFO_TYPE7(0x010e),
        SYS_INFO_TYPE8(0x010f),
        SYS_INFO_TYPE9(0x0110),
        SYS_INFO_TYPE10(0x0111),
        SYS_INFO_TYPE11(0x0112),
        SYS_INFO_TYPE11BIS(0x0113),
        SYS_INFO_TYPE12(0x0114),
        SYS_INFO_TYPE13(0x0115),
        SYS_INFO_TYPE13_1(0x0116),
        SYS_INFO_TYPE13_2(0x0117),
        SYS_INFO_TYPE13_3(0x0118),
        SYS_INFO_TYPE13_4(0x0119),
        SYS_INFO_TYPE14(0x011a),
        SYS_INFO_TYPE15(0x011b),
        SYS_INFO_TYPE15BIS(0x011c),
        SYS_INFO_TYPE15_1(0x011d),
        SYS_INFO_TYPE15_1BIS(0x011e),
        SYS_INFO_TYPE15_2(0x011f),
        SYS_INFO_TYPE15_2BIS(0x0120),
        SYS_INFO_TYPE15_2TER(0x0121),
        SYS_INFO_TYPE15_3(0x0122),
        SYS_INFO_TYPE15_3BIS(0x0123),
        SYS_INFO_TYPE15_4(0x0124),
        SYS_INFO_TYPE15_5(0x0125),
        SYS_INFO_TYPE15_6(0x0126),
        SYS_INFO_TYPE15_7(0x0127),
        SYS_INFO_TYPE15_8(0x0128),
        SYS_INFO_TYPE16(0x0129),
        SYS_INFO_TYPE17(0x012a),
        SYS_INFO_TYPE18(0x012b),
        SYS_INFO_TYPE19(0x012c),
        SYS_INFO_TYPE20(0x012d),
        SYS_INFO_TYPE21(0x012e),
        SYS_INFO_TYPE22(0x012f),
        SYS_INFO_TYPE_SB1(0x0130),
        SYS_INFO_TYPE_SB2(0x0131),
        TO_TARGET_RNC_CONTAINER(0x0132),
        TARGET_RNC_TO_SOURCE_RNC_CONTAINER(0x0133);

        private final int index;
        private static final UmtsRRCSubType[] values = values();

        UmtsRRCSubType(int index) {
            this.index = index;
        }

        public static UmtsRRCSubType valueOf(int x) {
            for (UmtsRRCSubType type : values) {
                if (type.index == x) {
                    return type;
                }
            }
            return UNKNOWN;
        }
    }

    public enum LteRRCSubType implements IGsmTapV3SubType {
        UNKNOWN(-1),
        BCCH_BCH(0x0001),
        BCCH_BCH_MBMS(0x0002),
        BCCH_DL_SCH(0x0003),
        BCCH_DL_SCH_BR(0x0004),
        BCCH_DL_SCH_MBMS(0x0005),
        MCCH(0x0006),
        PCCH(0x0007),
        DL_CCCH(0x0008),
        DL_DCCH(0x0009),
        UL_CCCH(0x000a),
        UL_DCCH(0x000b),
        SC_MCCH(0x000c),
        SBCCH_SL_BCH(0x0101),
        SBCCH_SL_BCH_V2X(0x0102),
        BCCH_BCH_NB(0x0201),
        BCCH_BCH_TDD_NB(0x0202),
        BCCH_DL_SCH_NB(0x0203),
        PCCH_NB(0x0204),
        DL_CCCH_NB(0x0205),
        DL_DCCH_NB(0x0206),
        UL_CCCH_NB(0x0207),
        SC_MCCH_NB(0x0208),
        UL_DCCH_NB(0x0209);

        private final int index;
        private static final LteRRCSubType[] values = values();

        LteRRCSubType(int index) {
            this.index = index;
        }

        public static LteRRCSubType valueOf(int x) {
            for (LteRRCSubType type : values) {
                if (type.index == x) {
                    return type;
                }
            }
            return UNKNOWN;
        }
    }

    public enum NrRRCSubType implements IGsmTapV3SubType {
        UNKNOWN(-1),
        BCCH_BCH(0x0001),
        BCCH_DL_SCH(0x0002),
        DL_CCCH(0x0003),
        DL_DCCH(0x0004),
        MCCH(0x0005),
        PCCH(0x0006),
        UL_CCCH(0x0007),
        UL_CCCH1(0x0008),
        UL_DCCH(0x0009),
        SBCCH_SL_BCH(0x0101),
        SCCH(0x0102),
        RRC_RECONFIGURATION(0x0201),
        RRC_RECONFIGURATION_COMPLETE(0x0202),
        UE_MRDC_CAPABILITY(0x0203),
        UE_NR_CAPABILITY(0x0204),
        UE_RADIO_ACCESS_CAPABILITY_INFORMATION(0x0205),
        UE_RADIO_PAGING_INFORMATION(0x0206),
        SIB1(0x0207),
        SIB2(0x0208),
        SIB3(0x0209),
        SIB4(0x020a),
        SIB5(0x020b),
        SIB6(0x020c),
        SIB7(0x020d),
        SIB8(0x020e),
        SIB9(0x020f),
        SIB10_R16(0x0210),
        SIB11_R16(0x0211),
        SIB12_R16(0x0212),
        SIB13_R16(0x0213),
        SIB14_R16(0x0214),
        SIB15_R17(0x0215),
        SIB16_R17(0x0216),
        SIB17_R17(0x0217),
        SIB18_R17(0x0218),
        SIB19_R17(0x0219),
        SIB20_R17(0x021a),
        SIB21_R17(0x021b),
        SIB22_R18(0x021c),
        SIB23_R18(0x021d),
        SIB24_R18(0x021e),
        SIB25_R18(0x021f),
        SIB17BIS_R18(0x0220);

        private final int index;
        private static final NrRRCSubType[] values = values();

        NrRRCSubType(int index) {
            this.index = index;
        }

        public static NrRRCSubType valueOf(int x) {
            for (NrRRCSubType type : values) {
                if (type.index == x) {
                    return type;
                }
            }
            return UNKNOWN;
        }
    }

    public enum NASSubType implements IGsmTapV3SubType {
        UNKNOWN(-1),
        PLAIN(0x0000),
        SEC_HEADER(0x0001);

        private final int index;
        private static final NASSubType[] values = values();

        NASSubType(int index) {
            this.index = index;
        }

        public static NASSubType valueOf(int x) {
            for (NASSubType type : values) {
                if (type.index == x) {
                    return type;
                }
            }
            return UNKNOWN;
        }
    }
}
