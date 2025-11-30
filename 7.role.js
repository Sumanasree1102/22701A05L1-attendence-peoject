export const managerOnly = (req, res, next) => {
  if (req.user.role !== "manager")
    return res.status(403).json({ msg: "Managers only" });

  next();
};
