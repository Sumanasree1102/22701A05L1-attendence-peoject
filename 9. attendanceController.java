import Attendance from "../models/Attendance.js";

const today = new Date().toISOString().split("T")[0];

export const checkIn = async (req, res) => {
  const exists = await Attendance.findOne({ userId: req.user.id, date: today });

  if (exists) return res.json({ msg: "Already checked in" });

  const data = await Attendance.create({
    userId: req.user.id,
    date: today,
    checkInTime: new Date().toLocaleTimeString(),
    status: "present"
  });

  res.json(data);
};

export const checkOut = async (req, res) => {
  const entry = await Attendance.findOne({ userId: req.user.id, date: today });

  if (!entry) return res.json({ msg: "Not checked in today" });

  entry.checkOutTime = new Date().toLocaleTimeString();

  entry.totalHours =
    (new Date() - new Date(today + " " + entry.checkInTime)) / 3600000;

  await entry.save();
  res.json(entry);
};

export const myHistory = async (req, res) => {
  const data = await Attendance.find({ userId: req.user.id });
  res.json(data);
};

export const allAttendance = async (req, res) => {
  const data = await Attendance.find().populate("userId");
  res.json(data);
};
