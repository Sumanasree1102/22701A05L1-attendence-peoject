import express from "express";
import { protect } from "../middleware/auth.js";
import { managerOnly } from "../middleware/role.js";
import {
  checkIn,
  checkOut,
  myHistory,
  allAttendance
} from "../controllers/attendanceController.js";

const router = express.Router();

router.post("/checkin", protect, checkIn);
router.post("/checkout", protect, checkOut);
router.get("/my-history", protect, myHistory);

router.get("/all", protect, managerOnly, allAttendance);

export default router;
